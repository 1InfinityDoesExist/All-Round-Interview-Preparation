package com.codivora.education.construction.domain;

public final class SafeDerived {
  private final String message;

  private SafeDerived(String message) {
    this.message = message;
  }

  public static SafeDerived create(String message) {
    SafeDerived result = new SafeDerived(message);
    result.initialize();
    return result;
  }

  public int initialize() {
    return message.length();
  }
}
