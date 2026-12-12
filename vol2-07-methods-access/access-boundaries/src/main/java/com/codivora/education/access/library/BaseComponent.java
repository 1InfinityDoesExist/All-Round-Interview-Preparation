package com.codivora.education.access.library;

public class BaseComponent {
  public String publicOperation() {
    return "public";
  }

  protected String protectedOperation() {
    return "protected";
  }

  String packageOperation() {
    return "package-private";
  }

  private String privateOperation() {
    return "private";
  }

  public String invokePrivateInternally() {
    return privateOperation();
  }
}
