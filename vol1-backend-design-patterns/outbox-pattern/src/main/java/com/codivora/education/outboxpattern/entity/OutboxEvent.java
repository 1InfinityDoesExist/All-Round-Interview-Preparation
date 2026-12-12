package com.codivora.education.outboxpattern.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

/**
 * A durable record of "I need to publish this event later" — written in the same local transaction
 * as the business row it describes. Publishing it to a real broker is a separate, later step
 * performed by {@link com.codivora.education.outboxpattern.relay.OutboxRelay}.
 */
@Entity
public class OutboxEvent {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String eventType;
  private String payload;
  private Instant createdAt;
  private boolean published;

  protected OutboxEvent() {
    // JPA
  }

  public OutboxEvent(String eventType, String payload) {
    this.eventType = eventType;
    this.payload = payload;
    this.createdAt = Instant.now();
    this.published = false;
  }

  public Long getId() {
    return id;
  }

  public String getEventType() {
    return eventType;
  }

  public String getPayload() {
    return payload;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public boolean isPublished() {
    return published;
  }

  public void markPublished() {
    this.published = true;
  }
}
