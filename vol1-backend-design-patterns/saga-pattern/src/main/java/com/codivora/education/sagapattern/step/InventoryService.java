package com.codivora.education.sagapattern.step;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * A local step in the Saga. In a real system this would be a separate microservice called over the
 * network; here it's an in-process stand-in so the orchestration logic — the part actually being
 * taught — can run with zero external infrastructure.
 */
@Service
public class InventoryService {

  private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

  public void reserve(String orderId) {
    log.info("[inventory] reserved stock for order {}", orderId);
  }

  public void release(String orderId) {
    log.info("[inventory] COMPENSATE: released stock for order {}", orderId);
  }
}
