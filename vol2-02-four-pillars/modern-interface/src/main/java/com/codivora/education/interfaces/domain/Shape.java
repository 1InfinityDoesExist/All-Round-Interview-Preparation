package com.codivora.education.interfaces.domain;

public sealed interface Shape permits Circle, Square {
  double area();

  default String describe() {
    return "area=" + round(area());
  }

  static Shape unit() {
    return new Square(1);
  }

  private static double round(double value) {
    return Math.rint(value * 100) / 100;
  }
}
