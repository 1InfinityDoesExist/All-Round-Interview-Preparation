package com.codivora.education.hashmapkeys.exception;

public class UnknownKeyModeException extends RuntimeException {
  public UnknownKeyModeException(String mode) {
    super("mode must be immutable or mutable; received: " + mode);
  }
}
