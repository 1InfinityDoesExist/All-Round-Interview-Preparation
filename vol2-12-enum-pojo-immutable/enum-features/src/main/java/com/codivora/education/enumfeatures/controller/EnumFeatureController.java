package com.codivora.education.enumfeatures.controller;

import com.codivora.education.enumfeatures.dto.EnumFeatureView;
import com.codivora.education.enumfeatures.dto.EnumRequest;
import com.codivora.education.enumfeatures.service.EnumFeatureService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/enums")
public class EnumFeatureController {
  private final EnumFeatureService service;

  public EnumFeatureController(EnumFeatureService service) {
    this.service = service;
  }

  @PostMapping("/evaluate")
  public EnumFeatureView evaluate(@RequestBody EnumRequest request) {
    return service.evaluate(request);
  }
}
