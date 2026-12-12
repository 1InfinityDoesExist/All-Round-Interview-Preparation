package com.codivora.education.interfaces.domain;

public interface FirstGreeting {
  default String greet() {
    return "first";
  }
}
