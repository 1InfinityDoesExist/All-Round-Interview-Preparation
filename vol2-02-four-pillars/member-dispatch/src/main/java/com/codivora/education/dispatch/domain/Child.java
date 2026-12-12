package com.codivora.education.dispatch.domain;

public final class Child extends Parent {
  public String name = "child";

  public static String kind() {
    return "child";
  }

  @Override
  public String who() {
    return "child";
  }
}
