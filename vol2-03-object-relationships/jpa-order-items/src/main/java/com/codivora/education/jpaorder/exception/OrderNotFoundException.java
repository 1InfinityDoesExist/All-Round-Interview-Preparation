package com.codivora.education.jpaorder.exception;

public class OrderNotFoundException extends RuntimeException {
  public OrderNotFoundException(long id) {
    super("order " + id + " was not found");
  }
}
