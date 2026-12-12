package com.codivora.education.capturelambda.controller;

import com.codivora.education.capturelambda.dto.CaptureView;
import com.codivora.education.capturelambda.service.CaptureMechanicsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/captures")
public class CaptureMechanicsController {
  private final CaptureMechanicsService service;

  public CaptureMechanicsController(CaptureMechanicsService service) {
    this.service = service;
  }

  @GetMapping
  public CaptureView inspect(@RequestParam int factor, @RequestParam int input) {
    return service.inspect(factor, input);
  }
}
