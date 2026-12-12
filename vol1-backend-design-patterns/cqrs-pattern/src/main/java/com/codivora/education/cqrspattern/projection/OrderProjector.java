package com.codivora.education.cqrspattern.projection;

import com.codivora.education.cqrspattern.read.OrderSummaryRepository;
import com.codivora.education.cqrspattern.read.OrderSummaryView;
import com.codivora.education.cqrspattern.write.OrderWriteModel;
import org.springframework.stereotype.Component;

/**
 * Turns a write-model row into a read-model row. In a production CQRS system this class would
 * typically be triggered asynchronously — by an event the write side published (Kafka, an Outbox
 * relay, a CDC stream) — which is exactly why there is a short, expected window where the write
 * side has new data the read side doesn't have yet ("eventual consistency", not a bug). Here it's
 * called synchronously, right after the write, purely so this module needs no message broker to
 * run. The pattern — write model and read model are two separate, independently-shaped stores — is
 * identical either way; only the synchronization mechanism differs.
 */
@Component
public class OrderProjector {

  private final OrderSummaryRepository orderSummaryRepository;

  public OrderProjector(OrderSummaryRepository orderSummaryRepository) {
    this.orderSummaryRepository = orderSummaryRepository;
  }

  public void project(OrderWriteModel order) {
    String displayLine =
        "Order #%d — %s (%s) — $%s"
            .formatted(
                order.getId(),
                order.getItemDescription(),
                order.getCustomerId(),
                order.getAmount());
    orderSummaryRepository.save(
        new OrderSummaryView(order.getId(), order.getCustomerId(), order.getAmount(), displayLine));
  }
}
