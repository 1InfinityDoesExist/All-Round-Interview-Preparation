package com.codivora.education.targettyping.controller;

import com.codivora.education.targettyping.dto.TargetTypingView;
import com.codivora.education.targettyping.service.TargetTypingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/target-typing")
public class TargetTypingController {
  private final TargetTypingService service;

  public TargetTypingController(TargetTypingService service) {
    this.service = service;
  }

  @GetMapping
  public TargetTypingView demonstrate(@RequestParam int input) {
    return service.demonstrate(input);
  }
}
