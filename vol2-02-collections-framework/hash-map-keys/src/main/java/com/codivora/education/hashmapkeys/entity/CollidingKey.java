package com.codivora.education.hashmapkeys.entity;

public record CollidingKey(int id) {
  @Override
  public int hashCode() {
    return 7;
  }
}
