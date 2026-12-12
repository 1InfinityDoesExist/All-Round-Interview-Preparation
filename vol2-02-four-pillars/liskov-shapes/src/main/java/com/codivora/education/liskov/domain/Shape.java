package com.codivora.education.liskov.domain;

public sealed interface Shape permits RectangleShape, SquareShape {
  int area();
}
