package com.codivora.education.restexceptioncontract.exception;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * A typed domain exception. It carries the facts the handler needs as fields, so the handler never
 * has to parse a message string to build the response.
 */
public class InsufficientFundsException extends RuntimeException {

  @Serial private static final long serialVersionUID = 1L;

  private final String accountId;
  private final BigDecimal shortfall;

  public InsufficientFundsException(String accountId, BigDecimal shortfall) {
    super("transfer rejected for account " + accountId + ", short by " + shortfall);
    this.accountId = accountId;
    this.shortfall = shortfall;
  }

  public String getAccountId() {
    return accountId;
  }

  public BigDecimal getShortfall() {
    return shortfall;
  }
}
