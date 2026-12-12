package com.codivora.education.construction.domain;

public final class UnsafeDerived extends UnsafeBase {
  private String message = "hello";

  @Override
  protected void initialize() {
    message.length();
  }
}
