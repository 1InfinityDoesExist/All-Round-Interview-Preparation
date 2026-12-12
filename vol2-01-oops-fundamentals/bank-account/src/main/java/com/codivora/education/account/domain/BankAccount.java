package com.codivora.education.account.domain;

import java.math.BigDecimal;

public final class BankAccount {
  private final String owner;
  private BigDecimal balance;

  public BankAccount(String owner, BigDecimal openingBalance) {
    if (owner == null || owner.isBlank()) {
      throw new IllegalArgumentException("owner must not be blank");
    }
    if (openingBalance.signum() < 0) {
      throw new IllegalArgumentException("opening balance must not be negative");
    }
    this.owner = owner;
    this.balance = openingBalance;
  }

  public void deposit(BigDecimal amount) {
    requirePositive(amount);
    balance = balance.add(amount);
  }

  public void withdraw(BigDecimal amount) {
    requirePositive(amount);
    if (amount.compareTo(balance) > 0) {
      throw new IllegalStateException("insufficient funds");
    }
    balance = balance.subtract(amount);
  }

  public String getOwner() {
    return owner;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  private void requirePositive(BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("amount must be greater than zero");
    }
  }
}
