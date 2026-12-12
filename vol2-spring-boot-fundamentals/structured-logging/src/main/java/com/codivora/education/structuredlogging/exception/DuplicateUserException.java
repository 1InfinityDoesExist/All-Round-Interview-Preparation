package com.codivora.education.structuredlogging.exception;

public class DuplicateUserException extends RuntimeException {
  public DuplicateUserException(long id) {
    super("A user with id " + id + " already exists");
  }
}
