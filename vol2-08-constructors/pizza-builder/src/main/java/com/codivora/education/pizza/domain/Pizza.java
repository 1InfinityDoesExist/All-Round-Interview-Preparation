package com.codivora.education.pizza.domain;

public final class Pizza {
  private final int size;
  private final boolean cheese;
  private final boolean olives;
  private final boolean mushrooms;

  private Pizza(Builder builder) {
    size = builder.size;
    cheese = builder.cheese;
    olives = builder.olives;
    mushrooms = builder.mushrooms;
  }

  public static Builder builder(int size) {
    return new Builder(size);
  }

  public int getSize() {
    return size;
  }

  public boolean hasCheese() {
    return cheese;
  }

  public boolean hasOlives() {
    return olives;
  }

  public boolean hasMushrooms() {
    return mushrooms;
  }

  public static final class Builder {
    private final int size;
    private boolean cheese;
    private boolean olives;
    private boolean mushrooms;

    private Builder(int size) {
      this.size = size;
    }

    public Builder cheese(boolean value) {
      cheese = value;
      return this;
    }

    public Builder olives(boolean value) {
      olives = value;
      return this;
    }

    public Builder mushrooms(boolean value) {
      mushrooms = value;
      return this;
    }

    public Pizza build() {
      if (size < 6 || size > 24) {
        throw new IllegalArgumentException("size must be between 6 and 24");
      }
      return new Pizza(this);
    }
  }
}
