package com.mrh.baraka_backend.repository;

import com.mrh.baraka_backend.entities.Basket;
import com.mrh.baraka_backend.entities.BasketStatus;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface BasketRepository extends JpaRepository<Basket, Long> {

    List<Basket> findByStatusAndPickupEndBefore(BasketStatus status, LocalDateTime pickupEnd);

    @Modifying
    @Transactional
    @Query(
            value = "UPDATE baskets SET available_quantity = available_quantity - 1 WHERE id = :id AND available_quantity > 0",
            nativeQuery = true
    )
    int decrementAvailableQuantity(@Param("id") Long id);

    @Modifying
    @Transactional
    @Query(
            value = "UPDATE baskets SET available_quantity = available_quantity - 1 WHERE id = :id AND available_quantity > 0",
            nativeQuery = true
    )
    int decrementStock(@Param("id") Long id);
}
