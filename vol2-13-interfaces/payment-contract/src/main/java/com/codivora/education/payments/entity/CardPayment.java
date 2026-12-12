package com.codivora.education.payments.entity;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class CardPayment implements Payment {
  @Override
  public String type() {
    return "card";
  }

  @Override
  public PaymentReceipt pay(BigDecimal amount) {
    return new PaymentReceipt("CARD", amount, "authorized");
  }
}
