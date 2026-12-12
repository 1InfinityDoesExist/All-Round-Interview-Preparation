package com.codivora.education.restexceptioncontract.controller;

import com.codivora.education.restexceptioncontract.dto.TransferReceipt;
import com.codivora.education.restexceptioncontract.service.TransferService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
  private final TransferService service;

  public TransferController(TransferService service) {
    this.service = service;
  }

  /** No try/catch here. The controller states the happy path only. */
  @PostMapping
  public TransferReceipt transfer(
      @RequestParam String accountId,
      @RequestParam BigDecimal balance,
      @RequestParam BigDecimal amount) {
    return service.transfer(accountId, balance, amount);
  }
}
