package com.mrh.baraka_backend.service;

import com.mrh.baraka_backend.dto.OrderRequest;
import com.mrh.baraka_backend.dto.OrderResponse;
import com.mrh.baraka_backend.entities.Basket;
import com.mrh.baraka_backend.entities.Order;
import com.mrh.baraka_backend.entities.OrderStatus;
import com.mrh.baraka_backend.entities.User;
import com.mrh.baraka_backend.exception.BusinessException;
import com.mrh.baraka_backend.mapper.OrderMapper;
import com.mrh.baraka_backend.repository.BasketRepository;
import com.mrh.baraka_backend.repository.OrderRepository;
import com.mrh.baraka_backend.repository.UserRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final BasketRepository basketRepository;
    private final UserRepository userRepository;
    private final BasketService basketService;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        Basket basket = basketRepository.findById(orderRequest.basketId())
                .orElseThrow(() -> new BusinessException("Basket not found"));

        if (!basket.isAvailable()) {
            throw new BusinessException("Basket is not available");
        }

        boolean isDonation = Boolean.TRUE.equals(orderRequest.isDonation());
        if (isDonation && !Boolean.TRUE.equals(basket.getIsSadaqaEligible())) {
            throw new BusinessException("Basket is not eligible for Sadaqa donation");
        }

        basketService.updateStock(basket.getId());

        User user = userRepository.findById(orderRequest.userId())
                .orElseThrow(() -> new BusinessException("User not found"));

        Order order = orderMapper.toEntity(orderRequest);
        order.setBasket(basket);
        order.setUser(user);
        order.setQrCodeIdentifier(UUID.randomUUID().toString());
        order.setStatus(OrderStatus.RESERVED);
        order.setTotalPrice(basket.getDiscountedPrice());
        order.setIsDonation(isDonation);

        Order savedOrder = orderRepository.save(order);
        log.info(
                "Order created id={} basketId={} userId={} donation={}",
                savedOrder.getId(),
                basket.getId(),
                user.getId(),
                savedOrder.getIsDonation()
        );

        return orderMapper.toResponse(savedOrder);
    }

    @Transactional
    public OrderResponse validateOrder(String qrCodeIdentifier) {
        Order order = orderRepository.findByQrCodeIdentifier(qrCodeIdentifier)
                .orElseThrow(() -> new BusinessException("Order not found"));

        if (order.getStatus() != OrderStatus.RESERVED) {
            throw new BusinessException("Order is not reserved");
        }

        order.setStatus(OrderStatus.COLLECTED);
        return orderMapper.toResponse(order);
    }
}
