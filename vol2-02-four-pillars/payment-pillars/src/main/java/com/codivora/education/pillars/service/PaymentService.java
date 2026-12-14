package com.codivora.education.pillars.service;

import com.codivora.education.pillars.domain.CardPayment;
import com.codivora.education.pillars.domain.Payment;
import com.codivora.education.pillars.domain.UpiPayment;
import com.codivora.education.pillars.dto.PaymentRequest;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
  private static final Map<String, Function<String, Payment>> FACTORIES =
      Map.of("UPI", UpiPayment::new, "CARD", CardPayment::new);

  public Map<String, Object> pay(PaymentRequest request) {
    Payment payment =
        Optional.ofNullable(FACTORIES.get(request.method().toUpperCase()))
            .orElseThrow(() -> new IllegalArgumentException("method must be UPI or CARD"))
            .apply(request.credential());
    return Map.of(
        "abstraction", "service depends on Payment",
        "encapsulation", "credential remains private and is exposed only in masked form",
        "inheritance", "payment implementations reuse SecuredPayment",
        "polymorphism", payment.pay(request.amount()));
  }
}
