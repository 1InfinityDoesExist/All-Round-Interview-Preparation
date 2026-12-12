package com.codivora.education.jpaorder.dto;

import com.codivora.education.jpaorder.entity.CustomerOrder;
import java.util.List;

public record OrderResponse(long id, List<ItemResponse> items) {
  public static OrderResponse from(CustomerOrder order) {
    return new OrderResponse(
        order.getId(),
        order.getItems().stream()
            .map(item -> new ItemResponse(item.getId(), item.getProduct()))
            .toList());
  }
}
