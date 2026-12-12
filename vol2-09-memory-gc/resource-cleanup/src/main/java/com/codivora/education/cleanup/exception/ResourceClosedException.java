package com.codivora.education.cleanup.exception;

public class ResourceClosedException extends RuntimeException {
  public ResourceClosedException(String resourceName) {
    super("Resource is already closed: " + resourceName);
  }
}
