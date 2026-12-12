package com.codivora.education.pillars.domain;

public abstract class SecuredPayment implements Payment {
  private final String maskedCredential;

  protected SecuredPayment(String credential) {
    if (credential == null || credential.isBlank()) {
      throw new IllegalArgumentException("credential must not be blank");
    }
    maskedCredential = mask(credential);
  }

  protected final String maskedCredential() {
    return maskedCredential;
  }

  private String mask(String value) {
    int visibleFrom = Math.max(0, value.length() - 4);
    return "*".repeat(visibleFrom) + value.substring(visibleFrom);
  }
}
