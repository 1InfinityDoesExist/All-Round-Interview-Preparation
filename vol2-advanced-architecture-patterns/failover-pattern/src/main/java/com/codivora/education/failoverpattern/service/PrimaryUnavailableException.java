package com.codivora.education.failoverpattern.service;

/** Thrown by {@link PrimaryService} while it's in its simulated-outage state. */
public class PrimaryUnavailableException extends RuntimeException {

  public PrimaryUnavailableException(String message) {
    super(message);
  }
}
