package com.codivora.education.initorder.domain;

public class ParentObject {
  static {
    TraceLog.add("parent-static");
  }

  private final int instance = TraceLog.add("parent-instance");

  protected ParentObject() {
    TraceLog.add("parent-constructor");
  }
}
