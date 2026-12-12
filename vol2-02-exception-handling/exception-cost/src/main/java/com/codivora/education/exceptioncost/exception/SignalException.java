package com.codivora.education.exceptioncost.exception;

/**
 * A control-flow signal, not a diagnostic. The four-argument {@code Throwable} constructor disables
 * suppression and, more importantly, the writable stack trace - so {@code fillInStackTrace}
 * captures nothing. Use this only where the throw site is already obvious and no one will ever read
 * a trace.
 */
public class SignalException extends RuntimeException {
  public SignalException(String message) {
    super(message, null, false, false);
  }
}
