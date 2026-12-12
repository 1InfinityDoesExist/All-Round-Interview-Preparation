package com.codivora.education.enumfeatures.entity;

public enum Status {
  ACTIVE(1, "Active"),
  PAUSED(2, "On hold"),
  CLOSED(3, "Closed");

  private final int code;
  private final String display;

  Status(int code, String display) {
    this.code = code;
    this.display = display;
  }

  public int getCode() {
    return code;
  }

  @Override
  public String toString() {
    return display;
  }
}
