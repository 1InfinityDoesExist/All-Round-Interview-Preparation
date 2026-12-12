package com.codivora.education.sam.entity;

@FunctionalInterface
public interface Operation {
  int apply(int left, int right);

  boolean equals(Object other);

  default String description() {
    return "binary integer operation";
  }

  static Operation addition() {
    return Integer::sum;
  }
}
