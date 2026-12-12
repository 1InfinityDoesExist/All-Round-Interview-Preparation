package com.codivora.education.iteratorbehavior.controller;

import com.codivora.education.iteratorbehavior.dto.IteratorBehaviorView;
import com.codivora.education.iteratorbehavior.service.IteratorBehaviorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/iterators")
public class IteratorBehaviorController {
  private final IteratorBehaviorService service;

  public IteratorBehaviorController(IteratorBehaviorService service) {
    this.service = service;
  }

  @GetMapping
  public IteratorBehaviorView demonstrate() {
    return service.demonstrate();
  }
}
