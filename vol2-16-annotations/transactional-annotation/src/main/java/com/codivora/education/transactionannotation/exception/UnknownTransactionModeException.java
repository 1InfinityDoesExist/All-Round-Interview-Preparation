package com.codivora.education.transactionannotation.exception;

public class UnknownTransactionModeException extends RuntimeException {
  public UnknownTransactionModeException(String mode) {
    super("mode must be success, failure, or self; received: " + mode);
  }
}
