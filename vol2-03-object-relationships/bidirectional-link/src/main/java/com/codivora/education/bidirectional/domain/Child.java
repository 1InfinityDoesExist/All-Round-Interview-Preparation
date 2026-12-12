package com.codivora.education.bidirectional.domain;

public final class Child {
  private final String name;
  private Parent parent;

  public Child(String name) {
    this.name = name;
  }

  void attachTo(Parent parent) {
    this.parent = parent;
  }

  public String name() {
    return name;
  }

  public String parentName() {
    return parent == null ? null : parent.name();
  }
}
