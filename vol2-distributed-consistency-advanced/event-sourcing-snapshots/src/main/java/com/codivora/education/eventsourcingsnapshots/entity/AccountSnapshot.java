package com.codivora.education.eventsourcingsnapshots.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * A periodic, point-in-time performance shortcut, NOT a replacement for the event log. {@code
 * account_event} rows are never deleted once a snapshot exists for them — the snapshot only lets
 * {@code getBalanceFast} skip replaying events older than {@code sequenceNumberAtSnapshot}; the
 * full audit trail / time-travel history the event log gives you is untouched.
 */
@Entity
@Table(name = "account_snapshot")
public class AccountSnapshot {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String accountId;
  private BigDecimal balanceAtSnapshot;
  private long sequenceNumberAtSnapshot;
  private Instant createdAt;

  protected AccountSnapshot() {
    // JPA
  }

  public AccountSnapshot(
      String accountId, BigDecimal balanceAtSnapshot, long sequenceNumberAtSnapshot) {
    this.accountId = accountId;
    this.balanceAtSnapshot = balanceAtSnapshot;
    this.sequenceNumberAtSnapshot = sequenceNumberAtSnapshot;
    this.createdAt = Instant.now();
  }

  public Long getId() {
    return id;
  }

  public String getAccountId() {
    return accountId;
  }

  public BigDecimal getBalanceAtSnapshot() {
    return balanceAtSnapshot;
  }

  public long getSequenceNumberAtSnapshot() {
    return sequenceNumberAtSnapshot;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }
}
