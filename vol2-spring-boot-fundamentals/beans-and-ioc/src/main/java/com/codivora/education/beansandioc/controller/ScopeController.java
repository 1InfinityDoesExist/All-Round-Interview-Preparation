package com.codivora.education.beansandioc.controller;

import com.codivora.education.beansandioc.bean.PrototypeCounterService;
import com.codivora.education.beansandioc.bean.RequestCounterService;
import com.codivora.education.beansandioc.bean.SingletonCounterService;
import com.codivora.education.beansandioc.dto.ScopeResponse;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ScopeController {
  private final SingletonCounterService singletonCounterService;
  private final ObjectProvider<PrototypeCounterService> prototypeCounterServiceProvider;
  private final RequestCounterService requestCounterService;

  public ScopeController(
      SingletonCounterService singletonCounterService,
      ObjectProvider<PrototypeCounterService> prototypeCounterServiceProvider,
      RequestCounterService requestCounterService) {
    this.singletonCounterService = singletonCounterService;
    this.prototypeCounterServiceProvider = prototypeCounterServiceProvider;
    this.requestCounterService = requestCounterService;
  }

  // Call this endpoint repeatedly: singletonInstanceId never changes, prototypeInstanceId is
  // different every single call (a fresh instance is pulled from the provider each time),
  // and requestInstanceId is different on every call too, because each HTTP call is its own
  // request and therefore its own request-scoped instance.
  @GetMapping("/scopes")
  public ScopeResponse scopes() {
    PrototypeCounterService freshPrototype = prototypeCounterServiceProvider.getObject();
    return new ScopeResponse(
        singletonCounterService.getInstanceId(),
        freshPrototype.getInstanceId(),
        requestCounterService.getInstanceId());
  }
}
