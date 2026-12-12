package com.codivora.education.bridges.entity;

public class StringSetter implements Setter<String> {
  private String lastValue;

  @Override
  public void set(String value) {
    lastValue = value;
  }

  public String getLastValue() {
    return lastValue;
  }
}
