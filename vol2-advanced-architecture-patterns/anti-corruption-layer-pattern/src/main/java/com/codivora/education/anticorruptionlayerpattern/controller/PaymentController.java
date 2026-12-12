package com.codivora.education.anticorruptionlayerpattern.controller;

import com.codivora.education.anticorruptionlayerpattern.domain.PaymentGatewayClient;
import com.codivora.education.anticorruptionlayerpattern.domain.PaymentResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Depends only on {@link PaymentGatewayClient} — the clean domain interface — and never imports
 * anything from the {@code legacy} package. This controller (and any code it calls) has no idea a
 * legacy gateway is involved at all.
 */
@RestController
public class PaymentController {

  private final PaymentGatewayClient paymentGatewayClient;

  public PaymentController(PaymentGatewayClient paymentGatewayClient) {
    this.paymentGatewayClient = paymentGatewayClient;
  }

  @GetMapping("/payments/{id}")
  public PaymentResult getPayment(@PathVariable String id) {
    return paymentGatewayClient.getPayment(id);
  }
}
