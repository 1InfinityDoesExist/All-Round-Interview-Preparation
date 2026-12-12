package com.codivora.education.transactionannotation.entity;

public interface OrderOperations {
  String execute(String mode);

  String selfInvoke();
}
