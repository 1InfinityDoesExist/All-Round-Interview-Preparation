package com.codivora.education.sagachoreography.service;

import com.codivora.education.sagachoreography.event.PaymentChargedEvent;
import com.codivora.education.sagachoreography.event.ShipmentCreatedEvent;
import com.codivora.education.sagachoreography.timeline.OrderTimeline;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * The last stop on the happy path. ShippingService only ever hears about an order by listening for
 * {@link PaymentChargedEvent} — it has no reference to PaymentService, and PaymentService has no
 * idea ShippingService exists.
 */
@Component
public class ShippingService {

  private static final Logger log = LoggerFactory.getLogger(ShippingService.class);

  private final ApplicationEventPublisher events;
  private final OrderTimeline timeline;

  public ShippingService(ApplicationEventPublisher events, OrderTimeline timeline) {
    this.events = events;
    this.timeline = timeline;
  }

  @EventListener
  public void onPaymentCharged(PaymentChargedEvent event) {
    log.info(
        "[choreography] ShippingService: received PaymentChargedEvent for order {}",
        event.orderId());
    timeline.append(event.orderId(), "Shipped: shipment created for order " + event.orderId());

    log.info(
        "[choreography] ShippingService: publishing ShipmentCreatedEvent for order {}",
        event.orderId());
    events.publishEvent(new ShipmentCreatedEvent(event.orderId()));
  }
}
