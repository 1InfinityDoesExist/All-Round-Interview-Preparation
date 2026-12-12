package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MyQueueTest {

  @Test
  void twoStacksProduceFifoOrdering() {
    MyQueue queue = new MyQueue();
    queue.push(1);
    queue.push(2);
    assertThat(queue.peek()).isEqualTo(1);
    assertThat(queue.pop()).isEqualTo(1);
    assertThat(queue.empty()).isFalse();
  }

  @Test
  void emptyIsTrueOnlyWhenBothStacksAreDrained() {
    MyQueue queue = new MyQueue();
    assertThat(queue.empty()).isTrue();
    queue.push(10);
    assertThat(queue.empty()).isFalse();
    queue.pop();
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void interleavedPushAndPopPreservesOrder() {
    MyQueue queue = new MyQueue();
    queue.push(1);
    queue.push(2);
    queue.pop();
    queue.push(3);
    assertThat(queue.pop()).isEqualTo(2);
    assertThat(queue.pop()).isEqualTo(3);
  }
}
