package com.codivora.education.resolution.domain;

public final class ResolutionExamples {
  private ResolutionExamples() {}

  public interface Greeting {
    default String greet() {
      return "interface default";
    }
  }

  public static class Parent {
    public String greet() {
      return "superclass method";
    }
  }

  public static class ClassWinner extends Parent implements Greeting {}

  public interface General {
    default String greet() {
      return "general interface";
    }
  }

  public interface Specific extends General {
    @Override
    default String greet() {
      return "specific interface";
    }
  }

  public static class SpecificWinner implements Specific {}

  public interface Left {
    default String greet() {
      return "left";
    }
  }

  public interface Right {
    default String greet() {
      return "right";
    }
  }

  public static class ExplicitWinner implements Left, Right {
    @Override
    public String greet() {
      return Left.super.greet() + " chosen over " + Right.super.greet();
    }
  }
}
