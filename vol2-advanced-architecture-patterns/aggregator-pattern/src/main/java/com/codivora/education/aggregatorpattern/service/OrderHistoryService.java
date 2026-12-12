package com.codivora.education.aggregatorpattern.service;

import com.codivora.education.aggregatorpattern.dto.OrderHistory;
import java.util.List;
import org.springframework.stereotype.Service;

/** Stands in for a network call to a separate order-service. */
@Service
public class OrderHistoryService {

  private static final long SIMULATED_LATENCY_MS = 100;

  public OrderHistory getOrderHistory(Long userId) {
    sleep(SIMULATED_LATENCY_MS);
    return new OrderHistory(userId, List.of("ORD-1001", "ORD-1002"), SIMULATED_LATENCY_MS);
  }

  private void sleep(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
