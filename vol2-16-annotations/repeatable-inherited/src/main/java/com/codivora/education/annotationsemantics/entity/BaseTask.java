package com.codivora.education.annotationsemantics.entity;

import com.codivora.education.annotationsemantics.annotation.Schedule;

public class BaseTask {
  @Schedule("DAILY")
  public String execute() {
    return "base";
  }
}
