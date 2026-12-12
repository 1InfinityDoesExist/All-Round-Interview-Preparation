package com.codivora.education.circuitbreaker;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

  private final AtomicInteger callCount = new AtomicInteger(0);

  /**
   * Simulates a flaky downstream "inventory" dependency: it fails on every 3rd call, or on demand
   * when {@code forceFail=true} is passed, so the circuit breaker's failure-rate threshold can be
   * tripped deterministically for testing.
   */
  @CircuitBreaker(name = "inventoryService", fallbackMethod = "fallback")
  public String checkInventory(String productId, boolean forceFail) {
    int count = callCount.incrementAndGet();
    if (forceFail || count % 3 == 0) {
      throw new DownstreamUnavailableException(
          "Simulated downstream failure on call #" + count + " for product " + productId);
    }
    return "Product " + productId + " is IN_STOCK (call #" + count + ", CLOSED path)";
  }

  // Fallback signature MUST match original method's params + a trailing Throwable.
  public String fallback(String productId, boolean forceFail, Throwable ex) {
    return "FALLBACK: inventory service unavailable for product "
        + productId
        + " ("
        + ex.getClass().getSimpleName()
        + ")";
  }
}
