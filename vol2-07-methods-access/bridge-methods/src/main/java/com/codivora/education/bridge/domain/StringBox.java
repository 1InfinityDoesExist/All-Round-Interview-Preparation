package com.codivora.education.bridge.domain;

public final class StringBox extends Box<String> {
  @Override
  public void set(String value) {
    super.set(value.strip());
  }
}
