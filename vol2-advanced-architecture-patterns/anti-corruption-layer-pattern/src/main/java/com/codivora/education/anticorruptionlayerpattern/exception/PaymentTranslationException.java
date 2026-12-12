package com.codivora.education.anticorruptionlayerpattern.exception;

/**
 * Thrown by the ACL's "Validation & Rules" step when the legacy gateway returns data that doesn't
 * meet the shape the domain model requires — the ACL defends the domain against a system that
 * offers no guarantees of its own, rather than letting a malformed record silently become a broken
 * {@code PaymentResult}.
 */
public class PaymentTranslationException extends RuntimeException {

  public PaymentTranslationException(String message) {
    super(message);
  }
}
