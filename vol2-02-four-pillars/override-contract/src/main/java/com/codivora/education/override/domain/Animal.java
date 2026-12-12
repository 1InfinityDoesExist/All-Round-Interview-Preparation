package com.codivora.education.override.domain;

import java.io.IOException;

public class Animal {
  protected Animal reproduce() throws IOException {
    return new Animal();
  }
}
