package com.codivora.education.concurrentcollections.controller;

import com.codivora.education.concurrentcollections.dto.ConcurrentCollectionsView;
import com.codivora.education.concurrentcollections.service.ConcurrentCollectionsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/concurrent-collections")
public class ConcurrentCollectionsController {
  private final ConcurrentCollectionsService service;

  public ConcurrentCollectionsController(ConcurrentCollectionsService service) {
    this.service = service;
  }

  @PostMapping
  public ConcurrentCollectionsView demonstrate() {
    return service.demonstrate();
  }
}
