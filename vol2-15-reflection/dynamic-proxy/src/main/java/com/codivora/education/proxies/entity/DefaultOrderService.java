package com.codivora.education.proxies.entity;

public class DefaultOrderService implements OrderService {
  @Override
  public String place(String orderId) {
    if ("fail".equalsIgnoreCase(orderId)) {
      throw new IllegalStateException("target rejected order");
    }
    return "placed " + orderId;
  }
}
