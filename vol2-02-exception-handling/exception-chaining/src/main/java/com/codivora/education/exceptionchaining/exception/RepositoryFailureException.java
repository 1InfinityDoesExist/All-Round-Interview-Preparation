package com.codivora.education.exceptionchaining.exception;

/** Low-level failure raised by the persistence layer. */
public class RepositoryFailureException extends Exception {
  public RepositoryFailureException(String message, Throwable cause) {
    super(message, cause);
  }
}
