package com.codivora.education.initorder.domain;

public final class ChildObject extends ParentObject {
  static {
    TraceLog.add("child-static");
  }

  private final int instance = TraceLog.add("child-instance");

  public ChildObject() {
    TraceLog.add("child-constructor");
  }
}
