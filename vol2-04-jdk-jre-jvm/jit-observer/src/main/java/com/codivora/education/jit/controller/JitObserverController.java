package com.codivora.education.jit.controller;

import com.codivora.education.jit.dto.JitRunResponse;
import com.codivora.education.jit.service.JitObserverService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jit")
public class JitObserverController {
  private final JitObserverService service;

  public JitObserverController(JitObserverService service) {
    this.service = service;
  }

  @GetMapping("/run")
  public JitRunResponse run(@RequestParam(defaultValue = "1000000") long iterations) {
    return service.run(iterations);
  }
}
