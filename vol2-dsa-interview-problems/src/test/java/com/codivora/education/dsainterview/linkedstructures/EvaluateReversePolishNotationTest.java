package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EvaluateReversePolishNotationTest {

  @Test
  void evaluatesSimpleAddThenMultiplyExpression() {
    assertThat(EvaluateReversePolishNotation.evalRPN(new String[] {"2", "1", "+", "3", "*"}))
        .isEqualTo(9);
  }

  @Test
  void evaluatesExpressionWithDivision() {
    assertThat(EvaluateReversePolishNotation.evalRPN(new String[] {"4", "13", "5", "/", "+"}))
        .isEqualTo(6);
  }

  @Test
  void singleTokenExpressionReturnsThatNumber() {
    assertThat(EvaluateReversePolishNotation.evalRPN(new String[] {"5"})).isEqualTo(5);
  }
}
