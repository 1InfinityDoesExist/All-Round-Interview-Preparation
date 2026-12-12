package com.codivora.education.chaining.domain;

import java.math.BigDecimal;

public final class Account extends OwnedResource {
  private final BigDecimal balance;

  public Account() {
    this("guest");
  }

  public Account(String owner) {
    this(owner, BigDecimal.ZERO);
  }

  public Account(String owner, BigDecimal balance) {
    super(owner);
    if (balance == null || balance.signum() < 0) {
      throw new IllegalArgumentException("balance must not be negative");
    }
    this.balance = balance;
  }

  public BigDecimal getBalance() {
    return balance;
  }
}
