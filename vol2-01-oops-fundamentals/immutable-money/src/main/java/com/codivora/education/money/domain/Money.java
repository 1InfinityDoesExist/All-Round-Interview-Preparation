package com.codivora.education.money.domain;

public record Money(long cents) {
  public Money {
    if (cents < 0) {
      throw new IllegalArgumentException("cents must not be negative");
    }
  }

  public Money plus(Money other) {
    return new Money(Math.addExact(cents, other.cents));
  }
}
