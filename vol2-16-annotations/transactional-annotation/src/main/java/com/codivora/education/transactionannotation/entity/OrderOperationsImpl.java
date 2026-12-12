package com.codivora.education.transactionannotation.entity;

import com.codivora.education.transactionannotation.annotation.TransactionalAction;

public class OrderOperationsImpl implements OrderOperations {
  @Override
  @TransactionalAction
  public String execute(String mode) {
    if ("failure".equals(mode)) {
      throw new IllegalStateException("order persistence failed");
    }
    return "order-persisted";
  }

  @Override
  public String selfInvoke() {
    return execute("success");
  }
}
