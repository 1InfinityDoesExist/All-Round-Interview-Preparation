package com.codivora.education.bridge.controller;

import com.codivora.education.bridge.service.BridgeMethodService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bridge-methods")
public class BridgeMethodController {
  private final BridgeMethodService service;

  public BridgeMethodController(BridgeMethodService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> inspect() {
    return service.inspect();
  }
}
