package com.codivora.education.sagapattern.step;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

  private static final Logger log = LoggerFactory.getLogger(ShippingService.class);

  public void createShipment(String orderId) {
    log.info("[shipping] created shipment for order {}", orderId);
  }

  public void cancelShipment(String orderId) {
    log.info("[shipping] COMPENSATE: cancelled shipment for order {}", orderId);
  }
}
