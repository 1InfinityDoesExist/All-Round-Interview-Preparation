package com.codivora.education.override.domain;

import java.io.FileNotFoundException;

public final class Cat extends Animal {
  @Override
  public Cat reproduce() throws FileNotFoundException {
    return new Cat();
  }
}
