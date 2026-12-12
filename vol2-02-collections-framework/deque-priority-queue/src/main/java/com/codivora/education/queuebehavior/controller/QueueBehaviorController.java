package com.codivora.education.queuebehavior.controller;

import com.codivora.education.queuebehavior.dto.QueueBehaviorView;
import com.codivora.education.queuebehavior.service.QueueBehaviorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/queues")
public class QueueBehaviorController {
  private final QueueBehaviorService service;

  public QueueBehaviorController(QueueBehaviorService service) {
    this.service = service;
  }

  @GetMapping
  public QueueBehaviorView demonstrate() {
    return service.demonstrate();
  }
}
