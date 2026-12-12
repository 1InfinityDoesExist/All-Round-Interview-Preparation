package com.codivora.education.chaining.service;

import com.codivora.education.chaining.domain.Account;
import com.codivora.education.chaining.dto.AccountRequest;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ConstructorChainingService {
  public Map<String, Object> defaultAccount() {
    return response(
        new Account(), "Account() -> Account(String) -> Account(String, BigDecimal) -> super");
  }

  public Map<String, Object> create(AccountRequest request) {
    return response(
        new Account(request.owner(), request.balance()),
        "parameterized constructor validates before returning");
  }

  private Map<String, Object> response(Account account, String path) {
    return Map.of("owner", account.getOwner(), "balance", account.getBalance(), "path", path);
  }
}
