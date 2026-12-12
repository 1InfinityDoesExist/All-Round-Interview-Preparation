package com.codivora.education.variables.domain;

public final class MutableBox {
  private int value;

  public MutableBox(int value) {
    this.value = value;
  }

  public void setValue(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
