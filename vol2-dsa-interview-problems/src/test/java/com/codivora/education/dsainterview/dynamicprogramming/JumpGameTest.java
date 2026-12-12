package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class JumpGameTest {

  @Test
  void reachableLastIndexReturnsTrue() {
    assertThat(JumpGame.canJump(new int[] {2, 3, 1, 1, 4})).isTrue();
  }

  @Test
  void unreachableLastIndexReturnsFalse() {
    assertThat(JumpGame.canJump(new int[] {3, 2, 1, 0, 4})).isFalse();
  }

  @Test
  void singleElementArrayIsAlreadyAtTheLastIndex() {
    assertThat(JumpGame.canJump(new int[] {0})).isTrue();
  }
}
