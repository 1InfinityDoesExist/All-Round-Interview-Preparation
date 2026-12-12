package com.codivora.education.generictypes.entity;

public record Pair<A, B>(A first, B second) {
  public static <X, Y> Pair<X, Y> of(X first, Y second) {
    return new Pair<>(first, second);
  }
}
