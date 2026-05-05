package com.mrh.baraka_backend.repository;

import com.mrh.baraka_backend.entities.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
}
