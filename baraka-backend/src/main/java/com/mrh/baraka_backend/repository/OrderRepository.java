package com.mrh.baraka_backend.repository;

import com.mrh.baraka_backend.entities.Order;
import com.mrh.baraka_backend.entities.OrderStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserIdAndStatus(Long userId, OrderStatus status);

    Optional<Order> findByQrCodeIdentifier(String qrCodeIdentifier);
}
