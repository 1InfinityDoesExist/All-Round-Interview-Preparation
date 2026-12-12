package com.codivora.education.equality.domain;

import java.util.Objects;

public final class MutablePoint {
  private int x;
  private final int y;

  public MutablePoint(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public void moveX(int newX) {
    x = newX;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof MutablePoint point && x == point.x && y == point.y;
  }

  @Override
  public int hashCode() {
    return Objects.hash(x, y);
  }
}
