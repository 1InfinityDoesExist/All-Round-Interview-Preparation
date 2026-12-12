package com.codivora.education.methoddispatch.domain;

public final class FancyPrinter extends Printer {
  @Override
  public String make() {
    return "fancy";
  }

  public static String kind() {
    return "fancy-static";
  }
}
