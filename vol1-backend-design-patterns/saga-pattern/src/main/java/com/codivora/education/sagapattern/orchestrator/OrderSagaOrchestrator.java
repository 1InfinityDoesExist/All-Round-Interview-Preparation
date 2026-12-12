package com.codivora.education.sagapattern.orchestrator;

import com.codivora.education.sagapattern.dto.CheckoutRequest;
import com.codivora.education.sagapattern.dto.SagaResult;
import com.codivora.education.sagapattern.step.InventoryService;
import com.codivora.education.sagapattern.step.PaymentService;
import com.codivora.education.sagapattern.step.ShippingService;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Component;

/**
 * A textbook Saga ORCHESTRATOR (as opposed to choreography): one place explicitly calls each local
 * step in order, and — if a later step fails — explicitly calls the compensating action for every
 * step that already succeeded, in reverse order.
 *
 * <p>Note what this is <em>not</em> doing: it never tries to "roll back" the payment charge as if
 * it never happened. The charge is a real, committed, historical fact; {@code refund()} is a brand
 * new, separate transaction that reverses its effect. That is the whole point of compensation over
 * classic rollback.
 */
@Component
public class OrderSagaOrchestrator {

  private final InventoryService inventoryService;
  private final PaymentService paymentService;
  private final ShippingService shippingService;

  public OrderSagaOrchestrator(
      InventoryService inventoryService,
      PaymentService paymentService,
      ShippingService shippingService) {
    this.inventoryService = inventoryService;
    this.paymentService = paymentService;
    this.shippingService = shippingService;
  }

  public SagaResult checkout(CheckoutRequest request) {
    String orderId = UUID.randomUUID().toString().substring(0, 8);
    List<String> log = new ArrayList<>();
    Deque<Runnable> compensations = new ArrayDeque<>();

    try {
      log.add("Step 1: Reserve Inventory — starting");
      inventoryService.reserve(orderId);
      compensations.push(() -> inventoryService.release(orderId));
      log.add("Step 1: Reserve Inventory — OK");

      log.add("Step 2: Charge Payment — starting");
      paymentService.charge(orderId, request.amount());
      compensations.push(() -> paymentService.refund(orderId, request.amount()));
      log.add("Step 2: Charge Payment — OK");

      log.add("Step 3: Create Shipment — starting");
      shippingService.createShipment(orderId);
      compensations.push(() -> shippingService.cancelShipment(orderId));
      log.add("Step 3: Create Shipment — OK");

      log.add("Saga COMPLETED for order " + orderId);
      return new SagaResult(orderId, "COMPLETED", log);

    } catch (RuntimeException failure) {
      log.add("FAILED: " + failure.getMessage());
      log.add("Running compensating transactions in reverse order...");
      while (!compensations.isEmpty()) {
        compensations.pop().run();
      }
      log.add("Saga COMPENSATED for order " + orderId);
      return new SagaResult(orderId, "COMPENSATED", log);
    }
  }
}
