package com.codivora.education.outboxpattern.relay;

import com.codivora.education.outboxpattern.entity.OutboxEvent;
import com.codivora.education.outboxpattern.publisher.EventPublisher;
import com.codivora.education.outboxpattern.repository.OutboxEventRepository;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * The relay half of the Outbox pattern. In production this is usually a Debezium/CDC connector
 * tailing the database's own change log (zero polling load); here it is the simplest honest
 * substitute — a polling loop — so the module needs nothing beyond H2 to run. Swapping polling for
 * CDC changes only this class; nobody else needs to know.
 */
@Component
public class OutboxRelay {

  private final OutboxEventRepository outboxEventRepository;
  private final EventPublisher eventPublisher;

  public OutboxRelay(OutboxEventRepository outboxEventRepository, EventPublisher eventPublisher) {
    this.outboxEventRepository = outboxEventRepository;
    this.eventPublisher = eventPublisher;
  }

  @Scheduled(fixedDelay = 2000)
  @Transactional
  public void relayPendingEvents() {
    List<OutboxEvent> pending = outboxEventRepository.findByPublishedFalseOrderByIdAsc();
    for (OutboxEvent event : pending) {
      eventPublisher.publish(event.getEventType(), event.getPayload());
      event.markPublished();
    }
  }
}
