package com.mrh.baraka_backend.dto;

import com.mrh.baraka_backend.entities.MerchantCategory;

public record MerchantDTO(
        Long id,
        String shopName,
        String address,
        Double latitude,
        Double longitude,
        String description,
        MerchantCategory category
) {
}
