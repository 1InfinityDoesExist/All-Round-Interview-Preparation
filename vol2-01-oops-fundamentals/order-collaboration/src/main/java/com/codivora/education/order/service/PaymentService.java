package com.codivora.education.order.service;

import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
  public String charge(BigDecimal amount) {
    if (amount.signum() <= 0) {
      throw new IllegalArgumentException("payment amount must be positive");
    }
    return "pay-" + UUID.randomUUID();
  }
}
