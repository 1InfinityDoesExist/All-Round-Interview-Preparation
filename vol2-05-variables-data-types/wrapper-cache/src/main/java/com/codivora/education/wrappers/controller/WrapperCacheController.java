package com.codivora.education.wrappers.controller;

import com.codivora.education.wrappers.service.WrapperCacheService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wrapper-cache")
public class WrapperCacheController {
  private final WrapperCacheService service;

  public WrapperCacheController(WrapperCacheService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
