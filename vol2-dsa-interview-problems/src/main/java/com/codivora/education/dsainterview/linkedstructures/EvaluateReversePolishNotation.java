package com.codivora.education.dsainterview.linkedstructures;

import java.util.Stack;

/** Chapter 5, Part 4, Problem 21: Evaluate Reverse Polish Notation. */
public class EvaluateReversePolishNotation {

  public static int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();

    for (String token : tokens) {
      if ("+-*/".contains(token) && token.length() == 1) {
        int b = stack.pop(), a = stack.pop();
        switch (token) {
          case "+":
            stack.push(a + b);
            break;
          case "-":
            stack.push(a - b);
            break;
          case "*":
            stack.push(a * b);
            break;
          case "/":
            stack.push(a / b);
            break;
        }
      } else {
        stack.push(Integer.parseInt(token));
      }
    }
    return stack.pop();
  }
}
