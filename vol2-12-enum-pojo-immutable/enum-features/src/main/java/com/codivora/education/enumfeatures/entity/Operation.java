package com.codivora.education.enumfeatures.entity;

public enum Operation {
  PLUS {
    @Override
    public int apply(int left, int right) {
      return left + right;
    }
  },
  TIMES {
    @Override
    public int apply(int left, int right) {
      return left * right;
    }
  };

  public abstract int apply(int left, int right);
}
