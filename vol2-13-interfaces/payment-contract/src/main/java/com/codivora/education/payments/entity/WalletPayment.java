package com.codivora.education.payments.entity;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class WalletPayment implements Payment {
  @Override
  public String type() {
    return "wallet";
  }

  @Override
  public PaymentReceipt pay(BigDecimal amount) {
    return new PaymentReceipt("WALLET", amount, "debited");
  }
}
