package com.codivora.education.sagapattern.controller;

import com.codivora.education.sagapattern.dto.CheckoutRequest;
import com.codivora.education.sagapattern.dto.SagaResult;
import com.codivora.education.sagapattern.orchestrator.OrderSagaOrchestrator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckoutController {

  private final OrderSagaOrchestrator orchestrator;

  public CheckoutController(OrderSagaOrchestrator orchestrator) {
    this.orchestrator = orchestrator;
  }

  @PostMapping("/checkout")
  public SagaResult checkout(@RequestBody CheckoutRequest request) {
    return orchestrator.checkout(request);
  }
}
