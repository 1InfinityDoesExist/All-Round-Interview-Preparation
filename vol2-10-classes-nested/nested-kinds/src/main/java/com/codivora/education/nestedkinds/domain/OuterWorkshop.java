package com.codivora.education.nestedkinds.domain;

import java.util.List;

public class OuterWorkshop {
  private final String outerState;

  public OuterWorkshop(String outerState) {
    this.outerState = outerState;
  }

  public List<NestedExample> examples(String capturedLocal) {
    class LocalOperation implements Operation {
      @Override
      public String execute() {
        return outerState + ":" + capturedLocal + ":local";
      }
    }

    Operation anonymous =
        new Operation() {
          @Override
          public String execute() {
            return outerState + ":" + capturedLocal + ":anonymous";
          }
        };

    StaticNested staticNested = new StaticNested();
    Inner inner = new Inner();
    LocalOperation local = new LocalOperation();
    return List.of(
        new NestedExample("static-nested", staticNested, staticNested.execute()),
        new NestedExample("inner", inner, inner.execute()),
        new NestedExample("local", local, local.execute()),
        new NestedExample("anonymous", anonymous, anonymous.execute()));
  }

  public static class StaticNested implements Operation {
    @Override
    public String execute() {
      return "works without an OuterWorkshop instance";
    }
  }

  public class Inner implements Operation {
    @Override
    public String execute() {
      return "reads outer state: " + outerState;
    }
  }

  public interface Operation {
    String execute();
  }

  public enum Mode {
    STATIC,
    INNER,
    LOCAL,
    ANONYMOUS
  }
}
