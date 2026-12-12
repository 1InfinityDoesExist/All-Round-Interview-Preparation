package com.codivora.education.methoddispatch.domain;

public class Printer {
  public String show(int value) {
    return "int:" + value;
  }

  public String show(long value) {
    return "long:" + value;
  }

  public String show(Integer value) {
    return "Integer:" + value;
  }

  public String make() {
    return "base";
  }

  public static String kind() {
    return "base-static";
  }
}
