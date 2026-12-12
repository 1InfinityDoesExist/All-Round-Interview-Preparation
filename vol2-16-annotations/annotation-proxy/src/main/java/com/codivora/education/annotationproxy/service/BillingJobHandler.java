package com.codivora.education.annotationproxy.service;

public class BillingJobHandler implements JobHandler {
  @Override
  public String handle() {
    return "billing-complete";
  }
}
