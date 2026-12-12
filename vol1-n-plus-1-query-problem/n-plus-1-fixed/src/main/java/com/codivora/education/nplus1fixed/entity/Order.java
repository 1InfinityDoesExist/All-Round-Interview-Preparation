package com.codivora.education.nplus1fixed.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// "order" is a reserved word in H2's SQL grammar, so the table needs an explicit non-reserved name.
@Entity
@Table(name = "customer_order")
public class Order {
  @Id @GeneratedValue private Long id;
  private String product;

  @ManyToOne private User user;

  protected Order() {}

  public Order(String product, User user) {
    this.product = product;
    this.user = user;
  }

  public Long getId() {
    return id;
  }

  public String getProduct() {
    return product;
  }

  public User getUser() {
    return user;
  }
}
