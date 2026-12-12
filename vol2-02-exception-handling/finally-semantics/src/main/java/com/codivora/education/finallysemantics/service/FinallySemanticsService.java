package com.codivora.education.finallysemantics.service;

import com.codivora.education.finallysemantics.dto.FinallyPathView;
import com.codivora.education.finallysemantics.dto.FinallySemanticsView;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FinallySemanticsService {

  public FinallySemanticsView describe() {
    return new FinallySemanticsView(
        List.of(
            normalPath(),
            caughtPath(),
            propagatedPath(),
            returnOverridePath(),
            exceptionMaskingPath()),
        List.of(
            "finally runs whether the try block completes normally or abruptly",
            "finally runs after the matching catch block, not before it",
            "a return inside finally overwrites the value the try block was returning",
            "a throw inside finally replaces the exception the try block was propagating",
            "put only cleanup in finally - never return or throw from it"));
  }

  private FinallyPathView normalPath() {
    boolean[] finallyRan = {false};
    String outcome;
    try {
      outcome = compute("ok");
    } finally {
      finallyRan[0] = true;
    }
    return new FinallyPathView(
        "normal", outcome, finallyRan[0], "finally runs after the try block completes normally");
  }

  private FinallyPathView caughtPath() {
    boolean[] finallyRan = {false};
    String outcome;
    try {
      outcome = compute("fail");
    } catch (IllegalStateException exception) {
      outcome = "caught " + exception.getMessage();
    } finally {
      finallyRan[0] = true;
    }
    return new FinallyPathView(
        "caught", outcome, finallyRan[0], "finally runs after the catch block, not instead of it");
  }

  private FinallyPathView propagatedPath() {
    boolean[] finallyRan = {false};
    String outcome;
    try {
      try {
        outcome = compute("fail");
      } finally {
        finallyRan[0] = true;
      }
    } catch (IllegalStateException exception) {
      outcome = "propagated " + exception.getMessage();
    }
    return new FinallyPathView(
        "propagated",
        outcome,
        finallyRan[0],
        "finally runs while the exception is on its way out, then the exception continues");
  }

  private FinallyPathView returnOverridePath() {
    return new FinallyPathView(
        "return-override",
        returnOverride(),
        true,
        "the try block returned \"from-try\" but finally returned, discarding that value");
  }

  private FinallyPathView exceptionMaskingPath() {
    String outcome;
    try {
      maskingOperation();
      outcome = "no exception reached the caller";
    } catch (RuntimeException exception) {
      outcome =
          exception.getClass().getSimpleName()
              + ": "
              + exception.getMessage()
              + " - the original IllegalStateException was lost";
    }
    return new FinallyPathView(
        "exception-masking",
        outcome,
        true,
        "an exception thrown from finally replaces the one thrown from try, hiding the real cause");
  }

  /**
   * Deliberately returns from {@code finally} to show the value override. Real code must never do
   * this, which is exactly why javac warns about it and why the warning is suppressed here.
   */
  @SuppressWarnings("finally")
  private String returnOverride() {
    try {
      return "from-try";
    } finally {
      return "from-finally";
    }
  }

  /** Deliberately throws from {@code finally} to show the original exception being masked. */
  @SuppressWarnings("finally")
  private void maskingOperation() {
    try {
      throw new IllegalStateException("original-failure");
    } finally {
      throw new IllegalArgumentException("masking-failure");
    }
  }

  private String compute(String mode) {
    if ("fail".equals(mode)) {
      throw new IllegalStateException("compute-failed");
    }
    return "computed";
  }
}
