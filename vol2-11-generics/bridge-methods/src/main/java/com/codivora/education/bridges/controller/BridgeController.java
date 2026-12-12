package com.codivora.education.bridges.controller;

import com.codivora.education.bridges.dto.BridgeView;
import com.codivora.education.bridges.service.BridgeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bridges")
public class BridgeController {
  private final BridgeService service;

  public BridgeController(BridgeService service) {
    this.service = service;
  }

  @GetMapping
  public BridgeView inspect() {
    return service.inspect();
  }
}
