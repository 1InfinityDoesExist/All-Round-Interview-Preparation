package com.codivora.education.minidi.controller;

import com.codivora.education.minidi.dto.DiView;
import com.codivora.education.minidi.service.DiDemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mini-di")
public class DiController {
  private final DiDemoService service;

  public DiController(DiDemoService service) {
    this.service = service;
  }

  @GetMapping("/order-service")
  public DiView orderService() {
    return service.orderService();
  }

  @GetMapping("/broken")
  public DiView broken() {
    return service.broken();
  }
}
