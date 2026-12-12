package com.codivora.education.collections.exception;

public class UnknownCollectionStyleException extends RuntimeException {
  public UnknownCollectionStyleException(String style) {
    super("style must be double-brace, standard, or immutable: " + style);
  }
}
