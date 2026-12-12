package com.codivora.education.restexceptioncontract.service;

import com.codivora.education.restexceptioncontract.dto.TransferReceipt;
import com.codivora.education.restexceptioncontract.exception.InsufficientFundsException;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class TransferService {

  /**
   * The service raises a typed domain exception and stops there. It does not know about HTTP status
   * codes, response bodies or correlation ids - mapping those is the advice's job, done once.
   */
  public TransferReceipt transfer(String accountId, BigDecimal balance, BigDecimal amount) {
    if (amount.compareTo(balance) > 0) {
      throw new InsufficientFundsException(accountId, amount.subtract(balance));
    }
    return new TransferReceipt(accountId, amount, balance.subtract(amount), "SETTLED");
  }
}
