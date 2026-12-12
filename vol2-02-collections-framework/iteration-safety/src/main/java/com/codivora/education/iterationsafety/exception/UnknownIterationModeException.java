package com.codivora.education.iterationsafety.exception;

public class UnknownIterationModeException extends RuntimeException {
  public UnknownIterationModeException(String mode) {
    super("mode must be unsafe, iterator, or remove-if; received: " + mode);
  }
}
