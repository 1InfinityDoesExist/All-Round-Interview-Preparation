package com.codivora.education.dsainterview.linkedstructures;

import java.util.Stack;

/** Chapter 5, Part 4, Problem 23: Implement Queue using Stacks. */
public class MyQueue {
  private final Stack<Integer> in = new Stack<>();
  private final Stack<Integer> out = new Stack<>();

  public void push(int x) {
    in.push(x);
  }

  public int pop() {
    peek();
    return out.pop();
  }

  public int peek() {
    if (out.isEmpty()) {
      while (!in.isEmpty()) {
        out.push(in.pop());
      }
    }
    return out.peek();
  }

  public boolean empty() {
    return in.isEmpty() && out.isEmpty();
  }
}
