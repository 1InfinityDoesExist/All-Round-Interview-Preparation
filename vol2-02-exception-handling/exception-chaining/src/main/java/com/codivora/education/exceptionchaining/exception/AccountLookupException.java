package com.codivora.education.exceptionchaining.exception;

/** Service-layer translation of a persistence failure. */
public class AccountLookupException extends RuntimeException {
  public AccountLookupException(String message) {
    super(message);
  }

  public AccountLookupException(String message, Throwable cause) {
    super(message, cause);
  }
}
