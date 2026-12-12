package com.codivora.education.dsainterview.linkedstructures;

import java.util.Stack;

/** Chapter 5, Part 4, Problem 20: Min Stack. */
public class MinStack {
  private final Stack<Integer> stack = new Stack<>();
  private final Stack<Integer> minStack = new Stack<>();

  public void push(int val) {
    stack.push(val);
    if (minStack.isEmpty() || val <= minStack.peek()) {
      minStack.push(val);
    }
  }

  public void pop() {
    if (stack.pop().equals(minStack.peek())) {
      minStack.pop();
    }
  }

  public int top() {
    return stack.peek();
  }

  public int getMin() {
    return minStack.peek();
  }
}
