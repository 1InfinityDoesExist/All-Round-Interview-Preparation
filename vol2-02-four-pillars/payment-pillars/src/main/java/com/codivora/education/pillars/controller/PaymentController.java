package com.codivora.education.pillars.controller;

import com.codivora.education.pillars.dto.PaymentRequest;
import com.codivora.education.pillars.service.PaymentService;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
  private final PaymentService service;

  public PaymentController(PaymentService service) {
    this.service = service;
  }

  @PostMapping
  public Map<String, Object> pay(@RequestBody PaymentRequest request) {
    return service.pay(request);
  }
}
