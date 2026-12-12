package com.codivora.education.idempotencypattern.controller;

import com.codivora.education.idempotencypattern.dto.ChargeRequest;
import com.codivora.education.idempotencypattern.dto.ChargeResponse;
import com.codivora.education.idempotencypattern.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

  private final PaymentService paymentService;

  public PaymentController(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  @PostMapping("/payments")
  public ResponseEntity<ChargeResponse> charge(
      @RequestHeader("Idempotency-Key") String idempotencyKey, @RequestBody ChargeRequest request) {
    return ResponseEntity.ok(paymentService.charge(idempotencyKey, request));
  }
}
