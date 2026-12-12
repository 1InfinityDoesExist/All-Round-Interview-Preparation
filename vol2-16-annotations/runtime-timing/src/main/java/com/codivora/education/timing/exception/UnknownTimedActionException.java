package com.codivora.education.timing.exception;

public class UnknownTimedActionException extends RuntimeException {
  public UnknownTimedActionException(String action) {
    super("No @Timed method named: " + action);
  }
}
