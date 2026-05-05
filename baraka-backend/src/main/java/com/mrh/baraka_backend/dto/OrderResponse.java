package com.mrh.baraka_backend.dto;

import com.mrh.baraka_backend.entities.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        String qrCodeIdentifier,
        OrderStatus status,
        BigDecimal totalPrice,
        Boolean isDonation,
        LocalDateTime createdAt,
        Long userId,
        Long basketId,
        String basketTitle
) {
}
