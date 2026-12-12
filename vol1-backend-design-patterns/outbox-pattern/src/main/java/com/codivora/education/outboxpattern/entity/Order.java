package com.codivora.education.outboxpattern.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

// "order" is a reserved SQL keyword (ORDER BY) — every database needs an escaped or
// renamed table name for it. Naming the table "orders" sidesteps the issue entirely.
@Entity
@Table(name = "orders")
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String customerId;
  private BigDecimal amount;

  protected Order() {
    // JPA
  }

  public Order(String customerId, BigDecimal amount) {
    this.customerId = customerId;
    this.amount = amount;
  }

  public Long getId() {
    return id;
  }

  public String getCustomerId() {
    return customerId;
  }

  public BigDecimal getAmount() {
    return amount;
  }
}
