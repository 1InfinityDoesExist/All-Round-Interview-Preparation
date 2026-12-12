package com.codivora.education.payments.entity;

import java.math.BigDecimal;

public interface Payment {
  String type();

  PaymentReceipt pay(BigDecimal amount);
}
