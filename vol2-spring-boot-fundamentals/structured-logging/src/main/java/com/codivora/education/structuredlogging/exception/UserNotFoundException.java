package com.codivora.education.structuredlogging.exception;

public class UserNotFoundException extends RuntimeException {
  public UserNotFoundException(long id) {
    super("User not found with id: " + id);
  }
}
