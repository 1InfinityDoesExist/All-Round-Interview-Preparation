package com.codivora.education.dependencyinjection.repository;

import org.springframework.stereotype.Component;

/** Stand-in "dependency" that all three greeting services below receive from Spring. */
@Component
public class GreetingRepository {
  public String fetchGreetingTemplate() {
    return "Hello, %s! This greeting was assembled by a dependency Spring injected for you.";
  }
}
