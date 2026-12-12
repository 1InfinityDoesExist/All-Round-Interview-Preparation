package com.codivora.education.stack.domain;

import java.util.ArrayDeque;
import java.util.Deque;

public final class ComposedStack {
  private final Deque<Integer> items = new ArrayDeque<>();

  public void push(int value) {
    items.push(value);
  }

  public int pop() {
    return items.pop();
  }

  public int size() {
    return items.size();
  }
}
