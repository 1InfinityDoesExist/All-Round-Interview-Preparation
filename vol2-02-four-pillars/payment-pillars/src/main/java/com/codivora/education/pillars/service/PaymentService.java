package com.codivora.education.pillars.service;

import com.codivora.education.pillars.domain.CardPayment;
import com.codivora.education.pillars.domain.Payment;
import com.codivora.education.pillars.domain.UpiPayment;
import com.codivora.education.pillars.dto.PaymentRequest;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
  public Map<String, Object> pay(PaymentRequest request) {
    Payment payment =
        switch (request.method().toUpperCase()) {
          case "UPI" -> new UpiPayment(request.credential());
          case "CARD" -> new CardPayment(request.credential());
          default -> throw new IllegalArgumentException("method must be UPI or CARD");
        };
    return Map.of(
        "abstraction", "service depends on Payment",
        "encapsulation", "credential remains private and is exposed only in masked form",
        "inheritance", "payment implementations reuse SecuredPayment",
        "polymorphism", payment.pay(request.amount()));
  }
}
