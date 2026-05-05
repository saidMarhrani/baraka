package com.mrh.baraka_backend.dto;

import com.mrh.baraka_backend.entities.BasketStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasketRequest {

    @NotNull
    private String title;

    private String description;

    @NotNull
    @Min(0)
    private BigDecimal originalPrice;

    @NotNull
    @Min(0)
    private BigDecimal discountedPrice;

    @Min(0)
    private int initialQuantity;

    @Min(0)
    private int availableQuantity;

    @NotNull
    private LocalDateTime pickupStart;

    @NotNull
    private LocalDateTime pickupEnd;

    @NotNull
    private Boolean isSadaqaEligible;

    @Builder.Default
    private BasketStatus status = BasketStatus.AVAILABLE;

    @NotNull
    private Long merchantId;
}
