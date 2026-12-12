package com.codivora.education.anticorruptionlayerpattern.legacy;

/**
 * The legacy system's own failure signal. This type must never escape the ACL boundary — {@code
 * PaymentAdapter} catches it and rethrows the application's own domain-specific {@code
 * PaymentNotFoundException} instead, exactly the way a raw SOAP fault or legacy error code should
 * never reach application code, per the pattern.
 */
public class LegacyPaymentNotFoundException extends RuntimeException {

  public LegacyPaymentNotFoundException(String message) {
    super(message);
  }
}
