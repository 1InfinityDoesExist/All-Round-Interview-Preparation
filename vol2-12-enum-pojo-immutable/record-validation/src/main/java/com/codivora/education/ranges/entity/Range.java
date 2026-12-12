package com.codivora.education.ranges.entity;

import com.codivora.education.ranges.exception.InvalidRangeException;

public record Range(int lower, int upper) {
  public Range {
    if (lower > upper) {
      throw new InvalidRangeException("lower must not exceed upper");
    }
  }

  public int width() {
    return upper - lower;
  }

  public static Range unit() {
    return new Range(0, 1);
  }
}
