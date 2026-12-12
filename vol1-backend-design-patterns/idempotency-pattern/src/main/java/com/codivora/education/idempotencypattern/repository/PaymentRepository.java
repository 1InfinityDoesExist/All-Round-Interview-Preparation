package com.codivora.education.idempotencypattern.repository;

import com.codivora.education.idempotencypattern.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {}
