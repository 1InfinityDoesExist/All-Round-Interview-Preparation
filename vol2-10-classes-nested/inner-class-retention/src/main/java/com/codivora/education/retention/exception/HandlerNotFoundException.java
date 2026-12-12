package com.codivora.education.retention.exception;

public class HandlerNotFoundException extends RuntimeException {
  public HandlerNotFoundException(String screenId) {
    super("No registered handler for screen: " + screenId);
  }
}
