package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinStackTest {

  @Test
  void tracksMinimumAsElementsArePushedAndPopped() {
    MinStack minStack = new MinStack();
    minStack.push(-2);
    minStack.push(0);
    minStack.push(-3);
    assertThat(minStack.getMin()).isEqualTo(-3);
    minStack.pop();
    assertThat(minStack.top()).isEqualTo(0);
    assertThat(minStack.getMin()).isEqualTo(-2);
  }

  @Test
  void singleElementStackReportsItselfAsMinimum() {
    MinStack minStack = new MinStack();
    minStack.push(5);
    assertThat(minStack.top()).isEqualTo(5);
    assertThat(minStack.getMin()).isEqualTo(5);
  }

  @Test
  void duplicateMinimumsSurviveASinglePop() {
    MinStack minStack = new MinStack();
    minStack.push(1);
    minStack.push(1);
    minStack.pop();
    assertThat(minStack.getMin()).isEqualTo(1);
  }
}
