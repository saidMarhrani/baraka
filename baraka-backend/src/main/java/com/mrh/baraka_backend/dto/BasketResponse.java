package com.mrh.baraka_backend.dto;

import com.mrh.baraka_backend.entities.BasketStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BasketResponse(
        Long id,
        String title,
        String description,
        BigDecimal originalPrice,
        BigDecimal discountedPrice,
        int initialQuantity,
        int availableQuantity,
        LocalDateTime pickupStart,
        LocalDateTime pickupEnd,
        Boolean isSadaqaEligible,
        BasketStatus status,
        Long version,
        Long merchantId,
        String merchantName
) {
}
