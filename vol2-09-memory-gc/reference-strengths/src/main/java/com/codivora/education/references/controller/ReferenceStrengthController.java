package com.codivora.education.references.controller;

import com.codivora.education.references.dto.ReferenceDemoResponse;
import com.codivora.education.references.dto.ReferenceTypeView;
import com.codivora.education.references.service.ReferenceStrengthService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/references")
public class ReferenceStrengthController {
  private final ReferenceStrengthService service;

  public ReferenceStrengthController(ReferenceStrengthService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public ReferenceDemoResponse demonstrate() {
    return service.demonstrate();
  }

  @GetMapping("/types")
  public List<ReferenceTypeView> types() {
    return service.types();
  }

  @GetMapping("/types/{type}")
  public ReferenceTypeView type(@PathVariable String type) {
    return service.type(type);
  }
}
