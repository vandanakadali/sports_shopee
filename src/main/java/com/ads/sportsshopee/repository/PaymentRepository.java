package com.ads.sportsshopee.repository;

import com.ads.sportsshopee.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
