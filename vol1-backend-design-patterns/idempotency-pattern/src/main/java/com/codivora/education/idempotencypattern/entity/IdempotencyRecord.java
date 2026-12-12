package com.codivora.education.idempotencypattern.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * One row per {@code Idempotency-Key} the server has ever seen, pointing at the payment that key's
 * request actually created. The key IS the primary key, so a second insert attempt for the same key
 * fails fast at the database level as a defense-in-depth backstop — but the real guard is the
 * "check, then in the same transaction insert both this record and the Payment" logic in {@code
 * PaymentService}.
 */
@Entity
public class IdempotencyRecord {

  @Id private String idempotencyKey;

  private Long paymentId;

  protected IdempotencyRecord() {
    // JPA
  }

  public IdempotencyRecord(String idempotencyKey, Long paymentId) {
    this.idempotencyKey = idempotencyKey;
    this.paymentId = paymentId;
  }

  public String getIdempotencyKey() {
    return idempotencyKey;
  }

  public Long getPaymentId() {
    return paymentId;
  }
}
