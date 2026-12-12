package com.codivora.education.loading.domain;

import java.util.concurrent.atomic.AtomicInteger;

public final class InitializationProbe {
  private static final AtomicInteger INITIALIZATIONS = new AtomicInteger();
  private static final int VALUE = initialize();

  private InitializationProbe() {}

  public static int value() {
    return VALUE;
  }

  public static int initializationCount() {
    return INITIALIZATIONS.get();
  }

  private static int initialize() {
    INITIALIZATIONS.incrementAndGet();
    return 5;
  }
}
