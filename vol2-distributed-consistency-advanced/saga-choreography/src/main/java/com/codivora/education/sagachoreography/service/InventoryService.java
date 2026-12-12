package com.codivora.education.sagachoreography.service;

import com.codivora.education.sagachoreography.event.InventoryReleasedEvent;
import com.codivora.education.sagachoreography.event.InventoryReservedEvent;
import com.codivora.education.sagachoreography.event.OrderPlacedEvent;
import com.codivora.education.sagachoreography.event.PaymentFailedEvent;
import com.codivora.education.sagachoreography.timeline.OrderTimeline;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Reacts to two events, each independently: the forward flow's {@link OrderPlacedEvent} (reserve
 * stock) and the failure flow's {@link PaymentFailedEvent} (release stock as compensation).
 * InventoryService has no method any other service calls — the only way anything happens here is by
 * publishing an event this class happens to be listening for.
 */
@Component
public class InventoryService {

  private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

  private final ApplicationEventPublisher events;
  private final OrderTimeline timeline;

  public InventoryService(ApplicationEventPublisher events, OrderTimeline timeline) {
    this.events = events;
    this.timeline = timeline;
  }

  @EventListener
  public void onOrderPlaced(OrderPlacedEvent event) {
    log.info(
        "[choreography] InventoryService: received OrderPlacedEvent for order {}", event.orderId());
    timeline.append(event.orderId(), "Reserved: inventory reserved for order " + event.orderId());

    log.info(
        "[choreography] InventoryService: publishing InventoryReservedEvent for order {}",
        event.orderId());
    events.publishEvent(new InventoryReservedEvent(event.orderId(), event.amount()));
  }

  /**
   * Compensation, choreography-style: nobody orchestrated this. InventoryService heard {@link
   * PaymentFailedEvent} and decided, on its own, to release what it reserved.
   */
  @EventListener
  public void onPaymentFailed(PaymentFailedEvent event) {
    log.info(
        "[choreography] InventoryService: received PaymentFailedEvent for order {}",
        event.orderId());
    timeline.append(
        event.orderId(),
        "Released: inventory released (compensation) for order " + event.orderId());

    log.info(
        "[choreography] InventoryService: publishing InventoryReleasedEvent for order {}",
        event.orderId());
    events.publishEvent(new InventoryReleasedEvent(event.orderId()));
  }
}
