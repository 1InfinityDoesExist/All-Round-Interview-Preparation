package com.codivora.education.interfaces.domain;

public interface SecondGreeting {
  default String greet() {
    return "second";
  }
}
