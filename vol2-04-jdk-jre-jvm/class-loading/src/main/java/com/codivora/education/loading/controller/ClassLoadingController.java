package com.codivora.education.loading.controller;

import com.codivora.education.loading.service.ClassLoadingService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/class-loading")
public class ClassLoadingController {
  private final ClassLoadingService service;

  public ClassLoadingController(ClassLoadingService service) {
    this.service = service;
  }

  @GetMapping("/load")
  public Map<String, Object> load() throws ClassNotFoundException {
    return service.loadWithoutInitialization();
  }

  @GetMapping("/initialize")
  public Map<String, Object> initialize() {
    return service.initializeOnActiveUse();
  }
}
