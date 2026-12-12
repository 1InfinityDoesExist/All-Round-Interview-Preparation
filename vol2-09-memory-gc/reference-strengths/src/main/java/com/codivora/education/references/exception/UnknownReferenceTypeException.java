package com.codivora.education.references.exception;

public class UnknownReferenceTypeException extends RuntimeException {
  public UnknownReferenceTypeException(String type) {
    super("Unsupported reference type: " + type);
  }
}
