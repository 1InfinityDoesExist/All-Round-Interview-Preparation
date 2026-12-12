package com.codivora.education.pillars.domain;

import com.codivora.education.pillars.dto.PaymentResponse;
import java.math.BigDecimal;

public final class UpiPayment extends SecuredPayment {
  public UpiPayment(String upiId) {
    super(upiId);
  }

  @Override
  public PaymentResponse pay(BigDecimal amount) {
    return new PaymentResponse("UPI", amount, maskedCredential(), "PAID");
  }
}
