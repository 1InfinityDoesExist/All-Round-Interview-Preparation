package com.codivora.education.enumsingleton.entity;

public final class ClassSingleton {
  private static final ClassSingleton INSTANCE = new ClassSingleton();

  private ClassSingleton() {}

  public static ClassSingleton getInstance() {
    return INSTANCE;
  }
}
