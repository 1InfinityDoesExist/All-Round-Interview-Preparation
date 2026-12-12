package com.codivora.education.timing.controller;

import com.codivora.education.timing.dto.TimedInvocationView;
import com.codivora.education.timing.service.TimingService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/timed-actions")
public class TimingController {
  private final TimingService service;

  public TimingController(TimingService service) {
    this.service = service;
  }

  @PostMapping("/{action}")
  public TimedInvocationView invoke(@PathVariable String action) {
    return service.invoke(action);
  }
}
