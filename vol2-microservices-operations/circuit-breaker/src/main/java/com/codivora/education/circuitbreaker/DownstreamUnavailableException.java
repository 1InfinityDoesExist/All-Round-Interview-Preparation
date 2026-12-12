package com.codivora.education.circuitbreaker;

public class DownstreamUnavailableException extends RuntimeException {
  public DownstreamUnavailableException(String message) {
    super(message);
  }
}
