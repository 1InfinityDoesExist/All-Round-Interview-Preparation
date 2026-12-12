package com.codivora.education.eventsourcingsnapshots.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * One immutable fact in an account's history: "this happened." Rows in this table are NEVER updated
 * or deleted — appending a new row is the only write this table ever sees.
 *
 * <p>Deliberately what is absent here: there is no {@code currentBalance} column anywhere in this
 * module's schema. The balance is never stored directly; it only ever exists as the derived result
 * of replaying these rows in {@code sequenceNumber} order. See {@link
 * com.codivora.education.eventsourcingsnapshots.service.AccountService}.
 *
 * <p>{@code amount} carries its own sign — a debit ("LaptopPurchased") is stored as a negative
 * amount, a credit ("SalaryReceived") as a positive one — so replay is always just "sum every
 * amount in order," never a type-switch on {@code eventType}.
 */
@Entity
@Table(name = "account_event")
public class AccountEvent {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String accountId;
  private String eventType;
  private BigDecimal amount;
  private long sequenceNumber;
  private Instant occurredAt;

  protected AccountEvent() {
    // JPA
  }

  public AccountEvent(String accountId, String eventType, BigDecimal amount, long sequenceNumber) {
    this.accountId = accountId;
    this.eventType = eventType;
    this.amount = amount;
    this.sequenceNumber = sequenceNumber;
    this.occurredAt = Instant.now();
  }

  public Long getId() {
    return id;
  }

  public String getAccountId() {
    return accountId;
  }

  public String getEventType() {
    return eventType;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public long getSequenceNumber() {
    return sequenceNumber;
  }

  public Instant getOccurredAt() {
    return occurredAt;
  }
}
