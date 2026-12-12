package com.codivora.education.descriptors.domain;

public final class MethodSamples {
  private MethodSamples() {}

  public static int add(int left, int right) {
    return left + right;
  }

  public static String greet(String name, int times) {
    return name.repeat(times);
  }

  public static void print(int[] data) {}
}
