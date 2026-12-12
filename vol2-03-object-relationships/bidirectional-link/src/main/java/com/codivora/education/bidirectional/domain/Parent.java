package com.codivora.education.bidirectional.domain;

import java.util.ArrayList;
import java.util.List;

public final class Parent {
  private final String name;
  private final List<Child> children = new ArrayList<>();

  public Parent(String name) {
    this.name = name;
  }

  public void addChildIncorrectly(Child child) {
    children.add(child);
  }

  public void addChild(Child child) {
    children.add(child);
    child.attachTo(this);
  }

  public String name() {
    return name;
  }

  public int childCount() {
    return children.size();
  }
}
