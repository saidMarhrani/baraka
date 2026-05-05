package com.mrh.baraka_backend.dto;

import jakarta.validation.constraints.NotNull;

public record OrderRequest(
        @NotNull Long basketId,
        @NotNull Long userId,
        Boolean isDonation
) {
}
