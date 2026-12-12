package com.codivora.education.equality.domain;

public final class BrokenPoint {
  private final int x;
  private final int y;

  public BrokenPoint(int x, int y) {
    this.x = x;
    this.y = y;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof BrokenPoint point)) {
      return false;
    }
    return x == point.x && y == point.y;
  }
}
