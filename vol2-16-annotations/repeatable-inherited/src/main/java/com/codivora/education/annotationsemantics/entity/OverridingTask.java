package com.codivora.education.annotationsemantics.entity;

public class OverridingTask extends BaseTask {
  @Override
  public String execute() {
    return "child";
  }
}
