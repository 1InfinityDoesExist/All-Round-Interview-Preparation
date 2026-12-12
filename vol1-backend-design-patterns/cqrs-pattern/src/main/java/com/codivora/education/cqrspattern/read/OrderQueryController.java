package com.codivora.education.cqrspattern.read;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders/summary")
public class OrderQueryController {

  private final OrderQueryService orderQueryService;

  public OrderQueryController(OrderQueryService orderQueryService) {
    this.orderQueryService = orderQueryService;
  }

  @GetMapping
  public List<OrderSummaryView> summaries(@RequestParam(required = false) String customerId) {
    return customerId == null
        ? orderQueryService.allSummaries()
        : orderQueryService.summariesFor(customerId);
  }
}
