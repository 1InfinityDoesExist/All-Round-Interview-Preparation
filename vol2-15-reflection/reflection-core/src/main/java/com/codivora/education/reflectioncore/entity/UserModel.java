package com.codivora.education.reflectioncore.entity;

public class UserModel {
  private String name;
  private final int age;

  public UserModel(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public String greeting() {
    return "Hello " + name + ", age " + age;
  }
}
