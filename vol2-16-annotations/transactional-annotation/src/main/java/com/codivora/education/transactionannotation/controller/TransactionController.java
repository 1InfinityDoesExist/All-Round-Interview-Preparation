package com.codivora.education.transactionannotation.controller;

import com.codivora.education.transactionannotation.dto.TransactionView;
import com.codivora.education.transactionannotation.service.TransactionDemoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
  private final TransactionDemoService service;

  public TransactionController(TransactionDemoService service) {
    this.service = service;
  }

  @PostMapping
  public TransactionView execute(@RequestParam String mode) {
    return service.execute(mode);
  }
}
