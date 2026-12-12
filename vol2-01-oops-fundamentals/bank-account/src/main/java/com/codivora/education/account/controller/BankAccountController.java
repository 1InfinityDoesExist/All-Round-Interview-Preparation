package com.codivora.education.account.controller;

import com.codivora.education.account.dto.AccountResponse;
import com.codivora.education.account.dto.AccountScenarioRequest;
import com.codivora.education.account.service.BankAccountService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {
  private final BankAccountService service;

  public BankAccountController(BankAccountService service) {
    this.service = service;
  }

  @PostMapping("/scenario")
  public AccountResponse run(@RequestBody AccountScenarioRequest request) {
    return service.run(request);
  }
}
