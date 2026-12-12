package com.codivora.education.liskov.domain;

public record RectangleShape(int width, int height) implements Shape {
  @Override
  public int area() {
    return width * height;
  }
}
