package com.codivora.education.minidi.service;

import com.codivora.education.minidi.dto.DiView;
import com.codivora.education.minidi.entity.BrokenComponent;
import com.codivora.education.minidi.entity.OrderService;
import org.springframework.stereotype.Service;

@Service
public class DiDemoService {
  private final MiniContainer container;

  public DiDemoService(MiniContainer container) {
    this.container = container;
  }

  public DiView orderService() {
    String constructor = container.selectedConstructor(OrderService.class);
    OrderService service = container.get(OrderService.class);
    return new DiView(
        OrderService.class.getSimpleName(),
        service.describe(),
        container.cachedTypes(),
        constructor,
        "select constructor, resolve parameter classes recursively, invoke, and cache");
  }

  public DiView broken() {
    container.get(BrokenComponent.class);
    throw new IllegalStateException();
  }
}
