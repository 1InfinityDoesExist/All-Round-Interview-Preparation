package com.codivora.education.retention.controller;

import com.codivora.education.retention.dto.HandlerView;
import com.codivora.education.retention.dto.RegistryView;
import com.codivora.education.retention.service.HandlerService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/handlers")
public class HandlerController {
  private final HandlerService service;

  public HandlerController(HandlerService service) {
    this.service = service;
  }

  @PostMapping("/unsafe/{screenId}")
  public HandlerView registerUnsafe(@PathVariable String screenId, @RequestParam int kilobytes) {
    return service.registerUnsafe(screenId, kilobytes);
  }

  @PostMapping("/safe/{screenId}")
  public HandlerView registerSafe(@PathVariable String screenId, @RequestParam int kilobytes) {
    return service.registerSafe(screenId, kilobytes);
  }

  @DeleteMapping("/{screenId}")
  public HandlerView unregister(@PathVariable String screenId) {
    return service.unregister(screenId);
  }

  @GetMapping
  public RegistryView status() {
    return service.status();
  }
}
