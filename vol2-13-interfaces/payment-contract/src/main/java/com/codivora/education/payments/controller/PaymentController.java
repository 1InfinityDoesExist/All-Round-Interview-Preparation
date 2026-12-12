package com.codivora.education.payments.controller;

import com.codivora.education.payments.dto.PaymentView;
import com.codivora.education.payments.service.PaymentService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
  private final PaymentService service;

  public PaymentController(PaymentService service) {
    this.service = service;
  }

  @PostMapping("/{type}")
  public PaymentView pay(@PathVariable String type, @RequestParam BigDecimal amount) {
    return service.pay(type, amount);
  }
}
