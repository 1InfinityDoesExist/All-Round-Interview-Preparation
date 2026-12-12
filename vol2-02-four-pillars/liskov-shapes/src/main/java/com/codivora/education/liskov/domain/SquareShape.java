package com.codivora.education.liskov.domain;

public record SquareShape(int side) implements Shape {
  @Override
  public int area() {
    return side * side;
  }
}
