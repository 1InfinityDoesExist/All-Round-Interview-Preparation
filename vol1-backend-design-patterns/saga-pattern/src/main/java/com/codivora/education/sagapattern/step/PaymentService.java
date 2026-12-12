package com.codivora.education.sagapattern.step;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

  private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
  private static final BigDecimal DECLINE_THRESHOLD = BigDecimal.valueOf(1000);

  /**
   * Deliberately declines any charge over 1000 so the Saga's compensation path is reachable without
   * wiring up a real, fallible payment gateway.
   */
  public void charge(String orderId, BigDecimal amount) {
    if (amount.compareTo(DECLINE_THRESHOLD) > 0) {
      throw new PaymentDeclinedException(
          "card declined for order " + orderId + ", amount " + amount);
    }
    log.info("[payment] charged {} for order {}", amount, orderId);
  }

  public void refund(String orderId, BigDecimal amount) {
    log.info("[payment] COMPENSATE: refunded {} for order {}", amount, orderId);
  }
}
