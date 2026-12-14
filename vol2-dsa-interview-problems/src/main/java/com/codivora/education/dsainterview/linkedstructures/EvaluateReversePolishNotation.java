package com.codivora.education.dsainterview.linkedstructures;

import java.util.Map;
import java.util.Stack;
import java.util.function.IntBinaryOperator;

/** Chapter 5, Part 4, Problem 21: Evaluate Reverse Polish Notation. */
public class EvaluateReversePolishNotation {
  private static final Map<String, IntBinaryOperator> OPERATORS =
      Map.of(
          "+", (a, b) -> a + b,
          "-", (a, b) -> a - b,
          "*", (a, b) -> a * b,
          "/", (a, b) -> a / b);

  public static int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();

    for (String token : tokens) {
      if ("+-*/".contains(token) && token.length() == 1) {
        int b = stack.pop(), a = stack.pop();
        stack.push(OPERATORS.get(token).applyAsInt(a, b));
      } else {
        stack.push(Integer.parseInt(token));
      }
    }
    return stack.pop();
  }
}
