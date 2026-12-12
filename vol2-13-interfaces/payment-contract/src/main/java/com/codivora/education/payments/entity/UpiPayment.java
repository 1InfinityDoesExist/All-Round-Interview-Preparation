package com.codivora.education.payments.entity;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class UpiPayment implements Payment {
  @Override
  public String type() {
    return "upi";
  }

  @Override
  public PaymentReceipt pay(BigDecimal amount) {
    return new PaymentReceipt("UPI", amount, "accepted");
  }
}
