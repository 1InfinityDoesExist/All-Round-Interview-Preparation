package com.codivora.education.callables.domain;

import java.util.function.Supplier;

public class CallableWorkshop {
  public static Runnable nonCapturingLambda() {
    return () -> {};
  }

  public static Runnable anonymousRunnable() {
    return new Runnable() {
      @Override
      public void run() {}
    };
  }

  public Supplier<String> lambdaThis() {
    return () -> this.getClass().getName();
  }

  public Supplier<String> anonymousThis() {
    return new Supplier<>() {
      @Override
      public String get() {
        return this.getClass().getName();
      }
    };
  }
}
