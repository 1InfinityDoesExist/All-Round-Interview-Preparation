package com.codivora.education.datashapes.entity;

public class UserPojo {
  private String name;

  public UserPojo(String name) {
    this.name = name;
  }

  public String name() {
    return name;
  }

  public void rename(String name) {
    this.name = name;
  }
}
