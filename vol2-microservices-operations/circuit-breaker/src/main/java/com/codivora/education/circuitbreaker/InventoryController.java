package com.codivora.education.circuitbreaker;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

  private final InventoryService inventoryService;
  private final CircuitBreakerRegistry circuitBreakerRegistry;

  public InventoryController(
      InventoryService inventoryService, CircuitBreakerRegistry circuitBreakerRegistry) {
    this.inventoryService = inventoryService;
    this.circuitBreakerRegistry = circuitBreakerRegistry;
  }

  @GetMapping("/inventory/{productId}")
  public String checkInventory(
      @PathVariable String productId, @RequestParam(defaultValue = "false") boolean fail) {
    return inventoryService.checkInventory(productId, fail);
  }

  /** Exposes the breaker's current CLOSED/OPEN/HALF_OPEN state directly, for easy verification. */
  @GetMapping("/circuit-state")
  public String circuitState() {
    return circuitBreakerRegistry.circuitBreaker("inventoryService").getState().name();
  }
}
