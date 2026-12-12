package com.codivora.education.records.domain;

public record NormalizedUser(String name) {
  public NormalizedUser {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name is required");
    }
    name = name.strip();
  }
}
