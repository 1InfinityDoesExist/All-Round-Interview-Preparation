package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ValidParenthesesTest {

  @Test
  void simpleMatchingPairIsValid() {
    assertThat(ValidParentheses.isValid("()")).isTrue();
  }

  @Test
  void mixedBracketTypesInOrderAreValid() {
    assertThat(ValidParentheses.isValid("()[]{}")).isTrue();
  }

  @Test
  void mismatchedBracketTypeIsInvalid() {
    assertThat(ValidParentheses.isValid("(]")).isFalse();
  }

  @Test
  void emptyStringIsValid() {
    assertThat(ValidParentheses.isValid("")).isTrue();
  }

  @Test
  void unclosedOpenerIsInvalid() {
    assertThat(ValidParentheses.isValid("(((")).isFalse();
  }
}
