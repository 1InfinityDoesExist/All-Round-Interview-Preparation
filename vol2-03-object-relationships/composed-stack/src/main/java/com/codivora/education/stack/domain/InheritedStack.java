package com.codivora.education.stack.domain;

import java.util.ArrayList;

public final class InheritedStack extends ArrayList<Integer> {
  public void push(int value) {
    add(value);
  }

  public int pop() {
    return remove(size() - 1);
  }
}
