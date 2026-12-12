package com.codivora.education.autoconfiguration.greeting;

public interface GreetingStyle {
  String apply(String name);

  String describe();
}
