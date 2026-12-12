package com.codivora.education.cqrspattern.write;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderCommandController {

  private final OrderCommandService orderCommandService;

  public OrderCommandController(OrderCommandService orderCommandService) {
    this.orderCommandService = orderCommandService;
  }

  @PostMapping
  public ResponseEntity<OrderWriteModel> createOrder(@RequestBody CreateOrderCommand command) {
    return ResponseEntity.status(HttpStatus.CREATED).body(orderCommandService.handle(command));
  }
}
