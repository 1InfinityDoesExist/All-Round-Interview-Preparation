package com.codivora.education.proxies.controller;

import com.codivora.education.proxies.dto.ProxyView;
import com.codivora.education.proxies.service.ProxyService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/proxies")
public class ProxyController {
  private final ProxyService service;

  public ProxyController(ProxyService service) {
    this.service = service;
  }

  @PostMapping("/orders")
  public ProxyView invoke(@RequestParam String orderId) {
    return service.invoke(orderId);
  }
}
