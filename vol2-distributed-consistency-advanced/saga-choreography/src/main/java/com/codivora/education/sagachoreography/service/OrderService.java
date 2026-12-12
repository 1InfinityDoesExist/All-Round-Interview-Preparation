package com.codivora.education.sagachoreography.service;

import com.codivora.education.sagachoreography.event.InventoryReleasedEvent;
import com.codivora.education.sagachoreography.event.OrderPlacedEvent;
import com.codivora.education.sagachoreography.event.ShipmentCreatedEvent;
import com.codivora.education.sagachoreography.timeline.OrderTimeline;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * One of four independent participants in this choreography. {@code OrderService} never calls
 * {@code InventoryService}, {@code PaymentService}, or {@code ShippingService} directly — it only
 * ever publishes {@link OrderPlacedEvent} and reacts to whichever events eventually come back. It
 * has no idea which services, if any, are listening.
 */
@Component
public class OrderService {

  private static final Logger log = LoggerFactory.getLogger(OrderService.class);

  private final ApplicationEventPublisher events;
  private final OrderTimeline timeline;
  private final Map<String, Order> orders = new ConcurrentHashMap<>();

  public OrderService(ApplicationEventPublisher events, OrderTimeline timeline) {
    this.events = events;
    this.timeline = timeline;
  }

  public String checkout(BigDecimal amount) {
    String orderId = UUID.randomUUID().toString().substring(0, 8);
    orders.put(orderId, new Order(orderId, amount, OrderStatus.PLACED));
    timeline.append(orderId, "Placed: order " + orderId + " placed, amount " + amount);

    log.info(
        "[choreography] OrderService: publishing OrderPlacedEvent for order {} amount {}",
        orderId,
        amount);
    events.publishEvent(new OrderPlacedEvent(orderId, amount));
    return orderId;
  }

  /**
   * Reacts to the forward flow's final event. Nothing told OrderService to do this — it
   * independently chose to listen for {@link ShipmentCreatedEvent}.
   */
  @EventListener
  public void onShipmentCreated(ShipmentCreatedEvent event) {
    log.info(
        "[choreography] OrderService: received ShipmentCreatedEvent for order {}", event.orderId());
    Optional.ofNullable(orders.get(event.orderId()))
        .ifPresent(order -> order.setStatus(OrderStatus.COMPLETED));
    timeline.append(event.orderId(), "Completed: order " + event.orderId() + " marked COMPLETED");
    log.info("[choreography] OrderService: order {} marked COMPLETED", event.orderId());
  }

  /**
   * Reacts to the compensation chain's final event — the choreography equivalent of "cancel the
   * order," triggered purely because InventoryService published {@link InventoryReleasedEvent}, not
   * because anything called OrderService directly.
   */
  @EventListener
  public void onInventoryReleased(InventoryReleasedEvent event) {
    log.info(
        "[choreography] OrderService: received InventoryReleasedEvent for order {}",
        event.orderId());
    Optional.ofNullable(orders.get(event.orderId()))
        .ifPresent(order -> order.setStatus(OrderStatus.CANCELLED));
    timeline.append(event.orderId(), "Cancelled: order " + event.orderId() + " marked CANCELLED");
    log.info("[choreography] OrderService: order {} marked CANCELLED", event.orderId());
  }

  public Optional<Order> findOrder(String orderId) {
    return Optional.ofNullable(orders.get(orderId));
  }
}
