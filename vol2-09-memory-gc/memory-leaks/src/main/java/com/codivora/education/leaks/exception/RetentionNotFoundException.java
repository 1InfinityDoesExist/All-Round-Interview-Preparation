package com.codivora.education.leaks.exception;

public class RetentionNotFoundException extends RuntimeException {
  public RetentionNotFoundException(String type, String key) {
    super(type + " is not retained: " + key);
  }
}
