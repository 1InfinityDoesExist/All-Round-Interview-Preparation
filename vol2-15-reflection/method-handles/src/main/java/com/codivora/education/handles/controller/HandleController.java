package com.codivora.education.handles.controller;

import com.codivora.education.handles.dto.HandleView;
import com.codivora.education.handles.service.HandleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/handles")
public class HandleController {
  private final HandleService service;

  public HandleController(HandleService service) {
    this.service = service;
  }

  @GetMapping
  public HandleView demonstrate() {
    return service.demonstrate();
  }
}
