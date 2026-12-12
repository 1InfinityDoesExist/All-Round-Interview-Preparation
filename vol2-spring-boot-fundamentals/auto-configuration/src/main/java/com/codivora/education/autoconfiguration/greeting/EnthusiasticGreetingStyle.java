package com.codivora.education.autoconfiguration.greeting;

public class EnthusiasticGreetingStyle implements GreetingStyle {
  @Override
  public String apply(String name) {
    return "GREAT TO SEE YOU, " + name.toUpperCase() + "!!!";
  }

  @Override
  public String describe() {
    return "enthusiastic (activated because app.greeting.enthusiastic=true)";
  }
}
