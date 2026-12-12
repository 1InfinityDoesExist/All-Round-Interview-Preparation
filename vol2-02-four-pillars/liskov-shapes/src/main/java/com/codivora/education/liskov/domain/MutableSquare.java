package com.codivora.education.liskov.domain;

public final class MutableSquare extends MutableRectangle {
  @Override
  public void setWidth(int side) {
    width = side;
    height = side;
  }

  @Override
  public void setHeight(int side) {
    width = side;
    height = side;
  }
}
