package com.codivora.education.minidi.entity;

import com.codivora.education.minidi.annotation.Inject;

public class OrderService {
  private final UserRepository repository;

  @Inject
  public OrderService(UserRepository repository) {
    this.repository = repository;
  }

  public String describe() {
    return "order owned by " + repository.findOwner();
  }
}
