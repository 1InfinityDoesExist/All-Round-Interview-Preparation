package com.codivora.education.pillars.domain;

import com.codivora.education.pillars.dto.PaymentResponse;
import java.math.BigDecimal;

public interface Payment {
  PaymentResponse pay(BigDecimal amount);
}
