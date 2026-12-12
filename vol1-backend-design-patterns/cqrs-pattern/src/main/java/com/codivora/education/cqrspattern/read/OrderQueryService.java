package com.codivora.education.cqrspattern.read;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderQueryService {

  private final OrderSummaryRepository orderSummaryRepository;

  public OrderQueryService(OrderSummaryRepository orderSummaryRepository) {
    this.orderSummaryRepository = orderSummaryRepository;
  }

  public List<OrderSummaryView> allSummaries() {
    return orderSummaryRepository.findAll();
  }

  public List<OrderSummaryView> summariesFor(String customerId) {
    return orderSummaryRepository.findByCustomerId(customerId);
  }
}
