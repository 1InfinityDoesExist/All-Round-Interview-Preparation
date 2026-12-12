package com.codivora.education.datashapes.entity;

import java.io.Serializable;

public class UserBean implements Serializable {
  private String name;

  public UserBean() {}

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
