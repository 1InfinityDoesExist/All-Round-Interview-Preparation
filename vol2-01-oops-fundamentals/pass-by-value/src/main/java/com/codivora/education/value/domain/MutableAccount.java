package com.codivora.education.value.domain;

public final class MutableAccount {
  private int balance;

  public MutableAccount(int balance) {
    this.balance = balance;
  }

  public void deposit(int amount) {
    balance += amount;
  }

  public int getBalance() {
    return balance;
  }
}
