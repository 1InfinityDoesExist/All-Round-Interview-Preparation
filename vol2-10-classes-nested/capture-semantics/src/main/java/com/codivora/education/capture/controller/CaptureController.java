package com.codivora.education.capture.controller;

import com.codivora.education.capture.dto.CaptureRequest;
import com.codivora.education.capture.dto.CaptureView;
import com.codivora.education.capture.service.CaptureService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/captures")
public class CaptureController {
  private final CaptureService service;

  public CaptureController(CaptureService service) {
    this.service = service;
  }

  @PostMapping
  public CaptureView demonstrate(@RequestBody CaptureRequest request) {
    return service.demonstrate(request);
  }
}
