package com.codivora.education.restcrudapi.exception;

public class AuthorNotFoundException extends RuntimeException {
  public AuthorNotFoundException(long id) {
    super("Author not found with id: " + id);
  }
}
