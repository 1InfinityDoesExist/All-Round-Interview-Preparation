package com.codivora.education.cqrspattern.write;

import com.codivora.education.cqrspattern.projection.OrderProjector;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderCommandService {

  private final OrderWriteRepository orderWriteRepository;
  private final OrderProjector orderProjector;

  public OrderCommandService(
      OrderWriteRepository orderWriteRepository, OrderProjector orderProjector) {
    this.orderWriteRepository = orderWriteRepository;
    this.orderProjector = orderProjector;
  }

  @Transactional
  public OrderWriteModel handle(CreateOrderCommand command) {
    OrderWriteModel order =
        orderWriteRepository.save(
            new OrderWriteModel(command.customerId(), command.itemDescription(), command.amount()));
    orderProjector.project(order);
    return order;
  }
}
