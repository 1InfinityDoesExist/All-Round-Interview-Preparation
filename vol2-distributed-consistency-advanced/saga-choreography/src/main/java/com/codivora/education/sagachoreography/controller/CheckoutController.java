package com.codivora.education.sagachoreography.controller;

import com.codivora.education.sagachoreography.dto.CheckoutRequest;
import com.codivora.education.sagachoreography.dto.CheckoutResponse;
import com.codivora.education.sagachoreography.dto.OrderStatusResponse;
import com.codivora.education.sagachoreography.service.OrderService;
import com.codivora.education.sagachoreography.timeline.OrderTimeline;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckoutController {

  private final OrderService orderService;
  private final OrderTimeline timeline;

  public CheckoutController(OrderService orderService, OrderTimeline timeline) {
    this.orderService = orderService;
    this.timeline = timeline;
  }

  /**
   * Triggers the whole chain by publishing one event and returning immediately. Spring's default
   * {@code ApplicationEventPublisher} dispatches listeners synchronously on this same thread, so by
   * the time this method returns, every listener in the reaction chain has already run — but the
   * RESPONSE deliberately doesn't hand back what happened, because in real choreography (a real
   * broker, separate services) it couldn't. See GET /orders/{id} for "what happened."
   */
  @PostMapping("/checkout")
  public ResponseEntity<CheckoutResponse> checkout(@RequestBody CheckoutRequest request) {
    String orderId = orderService.checkout(request.amount());
    return ResponseEntity.accepted().body(new CheckoutResponse(orderId));
  }

  @GetMapping("/orders/{id}")
  public ResponseEntity<OrderStatusResponse> getOrder(@PathVariable("id") String orderId) {
    return orderService
        .findOrder(orderId)
        .map(
            order ->
                ResponseEntity.ok(
                    new OrderStatusResponse(
                        order.getOrderId(), order.getStatus().name(), timeline.get(orderId))))
        .orElseGet(() -> ResponseEntity.notFound().build());
  }
}
