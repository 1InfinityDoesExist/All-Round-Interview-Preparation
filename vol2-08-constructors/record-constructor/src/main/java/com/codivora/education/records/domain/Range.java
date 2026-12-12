package com.codivora.education.records.domain;

public record Range(int lower, int upper) {
  public Range {
    if (lower > upper) {
      throw new IllegalArgumentException("lower must not exceed upper");
    }
  }
}
