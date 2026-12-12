package com.codivora.education.jpaorder.service;

import com.codivora.education.jpaorder.dto.CreateOrderRequest;
import com.codivora.education.jpaorder.dto.OrderResponse;
import com.codivora.education.jpaorder.entity.CustomerOrder;
import com.codivora.education.jpaorder.entity.LineItem;
import com.codivora.education.jpaorder.exception.OrderNotFoundException;
import com.codivora.education.jpaorder.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerOrderService {
  private final CustomerOrderRepository repository;

  public CustomerOrderService(CustomerOrderRepository repository) {
    this.repository = repository;
  }

  @Transactional
  public OrderResponse create(CreateOrderRequest request) {
    CustomerOrder order = CustomerOrder.create();
    request.products().stream().map(LineItem::new).forEach(order::addItem);
    return OrderResponse.from(repository.save(order));
  }

  @Transactional(readOnly = true)
  public OrderResponse find(long id) {
    return OrderResponse.from(findEntity(id));
  }

  @Transactional
  public OrderResponse removeItem(long orderId, long itemId) {
    CustomerOrder order = findEntity(orderId);
    order.removeItem(itemId);
    return OrderResponse.from(order);
  }

  private CustomerOrder findEntity(long id) {
    return repository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
  }
}
