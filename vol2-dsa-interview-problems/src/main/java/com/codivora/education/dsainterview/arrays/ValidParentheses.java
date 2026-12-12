package com.codivora.education.dsainterview.arrays;

import java.util.Stack;

/** Chapter 5, Part 2, Problem 8: Valid Parentheses. */
public class ValidParentheses {

  public static boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();
    for (char c : s.toCharArray()) {
      if (c == '(' || c == '{' || c == '[') {
        stack.push(c);
      } else {
        if (stack.isEmpty()) return false;
        char top = stack.pop();
        if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
          return false;
        }
      }
    }
    return stack.isEmpty();
  }
}
