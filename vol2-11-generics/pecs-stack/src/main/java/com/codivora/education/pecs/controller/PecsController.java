package com.codivora.education.pecs.controller;

import com.codivora.education.pecs.dto.PecsRequest;
import com.codivora.education.pecs.dto.PecsView;
import com.codivora.education.pecs.service.PecsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pecs")
public class PecsController {
  private final PecsService service;

  public PecsController(PecsService service) {
    this.service = service;
  }

  @PostMapping
  public PecsView demonstrate(@RequestBody PecsRequest request) {
    return service.demonstrate(request);
  }
}
