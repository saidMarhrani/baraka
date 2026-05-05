package com.mrh.baraka_backend.service;

import com.mrh.baraka_backend.dto.BasketRequest;
import com.mrh.baraka_backend.dto.BasketResponse;
import com.mrh.baraka_backend.entities.Basket;
import com.mrh.baraka_backend.entities.BasketStatus;
import com.mrh.baraka_backend.entities.Merchant;
import com.mrh.baraka_backend.exception.BusinessException;
import com.mrh.baraka_backend.mapper.BasketMapper;
import com.mrh.baraka_backend.repository.BasketRepository;
import com.mrh.baraka_backend.repository.MerchantRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BasketService {

    private final BasketRepository basketRepository;
    private final MerchantRepository merchantRepository;
    private final BasketMapper basketMapper;
    private final NotificationService notificationService;

    @Transactional
    public BasketResponse createBasket(BasketRequest basketRequest) {
        Merchant merchant = merchantRepository.findById(basketRequest.getMerchantId())
                .orElseThrow(() -> new BusinessException("Merchant not found"));

        Basket basket = basketMapper.toEntity(basketRequest);
        basket.setMerchant(merchant);

        if (basket.getStatus() == null) {
            basket.setStatus(BasketStatus.AVAILABLE);
        }

        BasketResponse response = basketMapper.toResponse(basketRepository.save(basket));
        notificationService.notifyNewBasketCreated(response);
        return response;
    }

    @Transactional(readOnly = true)
    public List<BasketResponse> getAvailableBaskets() {
        return basketRepository.findByStatusAndPickupEndBefore(BasketStatus.AVAILABLE, LocalDateTime.now())
                .stream()
                .map(basketMapper::toResponse)
                .toList();
    }

    @Transactional
    public void updateStock(Long basketId) {
        int updatedRows = basketRepository.decrementStock(basketId);
        if (updatedRows == 0) {
            throw new BusinessException("Basket stock is exhausted");
        }
    }
}
