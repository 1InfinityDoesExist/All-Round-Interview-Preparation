package com.codivora.education.annotationsemantics.entity;

import com.codivora.education.annotationsemantics.annotation.Schedule;

public class ReportTask {
  @Schedule("MONDAY")
  @Schedule("FRIDAY")
  public String generate() {
    return "report";
  }
}
