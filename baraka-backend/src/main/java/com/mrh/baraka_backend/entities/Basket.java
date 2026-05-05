package com.mrh.baraka_backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "baskets")
public class Basket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull
    @Min(0)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @NotNull
    @Min(0)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal discountedPrice;

    @Min(0)
    @Column(nullable = false)
    private int initialQuantity;

    @Min(0)
    @Column(nullable = false)
    private int availableQuantity;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime pickupStart;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime pickupEnd;

    @NotNull
    @Column(nullable = false)
    private Boolean isSadaqaEligible;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BasketStatus status;

    @Version
    private Long version;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Merchant merchant;

    public boolean isAvailable() {
        LocalDateTime now = LocalDateTime.now();
        return this.availableQuantity > 0
                && this.status == BasketStatus.AVAILABLE
                && now.isAfter(this.pickupStart)
                && now.isBefore(this.pickupEnd);
    }
}
