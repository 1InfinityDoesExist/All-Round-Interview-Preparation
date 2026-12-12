package com.codivora.education.leaks.controller;

import com.codivora.education.leaks.dto.LeakStatus;
import com.codivora.education.leaks.dto.PublishResult;
import com.codivora.education.leaks.dto.RetentionResult;
import com.codivora.education.leaks.service.MemoryLeakService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leaks")
public class MemoryLeakController {
  private final MemoryLeakService service;

  public MemoryLeakController(MemoryLeakService service) {
    this.service = service;
  }

  @PostMapping("/cache/{key}")
  public RetentionResult retainPayload(@PathVariable String key, @RequestParam int kilobytes) {
    return service.retainPayload(key, kilobytes);
  }

  @DeleteMapping("/cache/{key}")
  public RetentionResult releasePayload(@PathVariable String key) {
    return service.releasePayload(key);
  }

  @PostMapping("/listeners/{name}")
  public RetentionResult retainListener(@PathVariable String name) {
    return service.retainListener(name);
  }

  @DeleteMapping("/listeners/{name}")
  public RetentionResult releaseListener(@PathVariable String name) {
    return service.releaseListener(name);
  }

  @PostMapping("/events/{event}")
  public PublishResult publish(@PathVariable String event) {
    return service.publish(event);
  }

  @GetMapping("/status")
  public LeakStatus status() {
    return service.status();
  }
}
