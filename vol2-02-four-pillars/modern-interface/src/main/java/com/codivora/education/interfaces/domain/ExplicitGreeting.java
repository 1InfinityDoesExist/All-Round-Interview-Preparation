package com.codivora.education.interfaces.domain;

public final class ExplicitGreeting implements FirstGreeting, SecondGreeting {
  @Override
  public String greet() {
    return FirstGreeting.super.greet();
  }
}
