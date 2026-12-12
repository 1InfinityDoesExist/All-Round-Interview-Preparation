package com.codivora.education.resourcesuppression.entity;

import java.util.List;

public class TrackedResource implements AutoCloseable {
  private final String name;
  private final boolean failOnClose;
  private final List<String> events;

  public TrackedResource(String name, boolean failOnClose, List<String> events) {
    this.name = name;
    this.failOnClose = failOnClose;
    this.events = events;
    events.add("open:" + name);
  }

  @Override
  public void close() {
    events.add("close:" + name);
    if (failOnClose) {
      throw new IllegalStateException("close failed: " + name);
    }
  }
}
