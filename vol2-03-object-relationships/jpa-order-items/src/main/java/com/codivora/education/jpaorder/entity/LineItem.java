package com.codivora.education.jpaorder.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class LineItem {
  @Id @GeneratedValue private Long id;
  private String product;

  @ManyToOne(optional = false)
  private CustomerOrder order;

  protected LineItem() {}

  public LineItem(String product) {
    this.product = product;
  }

  public void attachTo(CustomerOrder order) {
    this.order = order;
  }

  public long getId() {
    return id == null ? 0 : id;
  }

  public String getProduct() {
    return product;
  }
}
