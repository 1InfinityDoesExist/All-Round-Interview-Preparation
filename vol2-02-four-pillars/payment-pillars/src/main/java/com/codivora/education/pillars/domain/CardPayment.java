package com.codivora.education.pillars.domain;

import com.codivora.education.pillars.dto.PaymentResponse;
import java.math.BigDecimal;

public final class CardPayment extends SecuredPayment {
  public CardPayment(String cardNumber) {
    super(cardNumber);
  }

  @Override
  public PaymentResponse pay(BigDecimal amount) {
    return new PaymentResponse("CARD", amount, maskedCredential(), "PAID");
  }
}
