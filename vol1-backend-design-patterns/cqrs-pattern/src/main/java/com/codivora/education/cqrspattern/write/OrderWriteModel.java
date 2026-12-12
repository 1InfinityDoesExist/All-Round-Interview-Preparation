package com.codivora.education.cqrspattern.write;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;

/**
 * The WRITE side: a normalized row, shaped for correctness (this is where you'd hang validation,
 * unique constraints, and business rules), not for convenient reading.
 */
@Entity
public class OrderWriteModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String customerId;
  private String itemDescription;
  private BigDecimal amount;

  protected OrderWriteModel() {
    // JPA
  }

  public OrderWriteModel(String customerId, String itemDescription, BigDecimal amount) {
    this.customerId = customerId;
    this.itemDescription = itemDescription;
    this.amount = amount;
  }

  public Long getId() {
    return id;
  }

  public String getCustomerId() {
    return customerId;
  }

  public String getItemDescription() {
    return itemDescription;
  }

  public BigDecimal getAmount() {
    return amount;
  }
}
