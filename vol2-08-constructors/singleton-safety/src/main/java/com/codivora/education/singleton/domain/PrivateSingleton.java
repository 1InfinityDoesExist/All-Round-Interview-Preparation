package com.codivora.education.singleton.domain;

public final class PrivateSingleton {
  private static final PrivateSingleton INSTANCE = new PrivateSingleton();

  private PrivateSingleton() {}

  public static PrivateSingleton instance() {
    return INSTANCE;
  }
}
