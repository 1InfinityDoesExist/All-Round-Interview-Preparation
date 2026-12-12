package com.codivora.education.sagachoreography.service;

import com.codivora.education.sagachoreography.event.InventoryReservedEvent;
import com.codivora.education.sagachoreography.event.PaymentChargedEvent;
import com.codivora.education.sagachoreography.event.PaymentFailedEvent;
import com.codivora.education.sagachoreography.timeline.OrderTimeline;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * The branch point of the whole saga. PaymentService doesn't know it's a branch point — it just
 * reacts to {@link InventoryReservedEvent} and publishes whichever of two events fits what
 * happened. Every other participant's behavior is entirely determined by which of those two events
 * it chooses to listen for.
 */
@Component
public class PaymentService {

  private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
  private static final BigDecimal DECLINE_THRESHOLD = BigDecimal.valueOf(1000);

  private final ApplicationEventPublisher events;
  private final OrderTimeline timeline;

  public PaymentService(ApplicationEventPublisher events, OrderTimeline timeline) {
    this.events = events;
    this.timeline = timeline;
  }

  /**
   * Deliberately declines any charge over 1000 — the same threshold and simulated decline the
   * orchestration module (saga-pattern) uses, so both coordination styles' failure paths are
   * directly comparable.
   */
  @EventListener
  public void onInventoryReserved(InventoryReservedEvent event) {
    log.info(
        "[choreography] PaymentService: received InventoryReservedEvent for order {}",
        event.orderId());

    if (event.amount().compareTo(DECLINE_THRESHOLD) > 0) {
      String reason = "amount " + event.amount() + " exceeds threshold " + DECLINE_THRESHOLD;
      timeline.append(
          event.orderId(),
          "PaymentFailed: payment declined for order " + event.orderId() + ", " + reason);
      log.info(
          "[choreography] PaymentService: DECLINED charge for order {} ({}), publishing PaymentFailedEvent",
          event.orderId(),
          reason);
      events.publishEvent(new PaymentFailedEvent(event.orderId(), event.amount(), reason));
      return;
    }

    timeline.append(
        event.orderId(),
        "Charged: payment of " + event.amount() + " charged for order " + event.orderId());
    log.info(
        "[choreography] PaymentService: charged {} for order {}, publishing PaymentChargedEvent",
        event.amount(),
        event.orderId());
    events.publishEvent(new PaymentChargedEvent(event.orderId(), event.amount()));
  }
}
