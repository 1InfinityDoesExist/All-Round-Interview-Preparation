package com.codivora.education.account.service;

import com.codivora.education.account.domain.BankAccount;
import com.codivora.education.account.dto.AccountResponse;
import com.codivora.education.account.dto.AccountScenarioRequest;
import org.springframework.stereotype.Service;

@Service
public class BankAccountService {
  public AccountResponse run(AccountScenarioRequest request) {
    BankAccount account = new BankAccount(request.owner(), request.openingBalance());
    account.deposit(request.deposit());
    account.withdraw(request.withdrawal());
    return new AccountResponse(account.getOwner(), account.getBalance());
  }
}
