package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.entities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}