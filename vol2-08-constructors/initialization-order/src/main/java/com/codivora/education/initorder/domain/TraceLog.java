package com.codivora.education.initorder.domain;

import java.util.ArrayList;
import java.util.List;

public final class TraceLog {
  private static final List<String> EVENTS = new ArrayList<>();

  private TraceLog() {}

  public static synchronized int add(String event) {
    EVENTS.add(event);
    return 0;
  }

  public static synchronized List<String> snapshot() {
    return List.copyOf(EVENTS);
  }
}
