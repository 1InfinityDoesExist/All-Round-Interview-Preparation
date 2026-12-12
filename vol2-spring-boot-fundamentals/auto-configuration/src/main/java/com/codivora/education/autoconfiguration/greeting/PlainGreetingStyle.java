package com.codivora.education.autoconfiguration.greeting;

public class PlainGreetingStyle implements GreetingStyle {
  @Override
  public String apply(String name) {
    return "Hello, " + name + ".";
  }

  @Override
  public String describe() {
    return "plain (default fallback -- registered via @ConditionalOnMissingBean)";
  }
}
