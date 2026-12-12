package com.codivora.education.variables.domain;

public final class ShadowedValue {
  private int value = 1;

  public int incorrectSet(int value) {
    value = value;
    return this.value;
  }

  public int correctSet(int value) {
    this.value = value;
    return this.value;
  }
}
