package com.codivora.education.ranges.controller;

import com.codivora.education.ranges.dto.RangeRequest;
import com.codivora.education.ranges.dto.RangeView;
import com.codivora.education.ranges.service.RangeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ranges")
public class RangeController {
  private final RangeService service;

  public RangeController(RangeService service) {
    this.service = service;
  }

  @PostMapping
  public RangeView create(@RequestBody RangeRequest request) {
    return service.create(request);
  }
}
