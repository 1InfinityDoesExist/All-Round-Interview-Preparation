package com.codivora.education.anticorruptionlayerpattern.exception;

/**
 * The application's own domain exception — what callers see instead of the legacy gateway's {@code
 * LegacyPaymentNotFoundException}.
 */
public class PaymentNotFoundException extends RuntimeException {

  public PaymentNotFoundException(String paymentId) {
    super("payment " + paymentId + " was not found");
  }
}
