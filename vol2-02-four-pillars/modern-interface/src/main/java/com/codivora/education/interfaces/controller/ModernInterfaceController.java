package com.codivora.education.interfaces.controller;

import com.codivora.education.interfaces.service.ModernInterfaceService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/modern-interface")
public class ModernInterfaceController {
  private final ModernInterfaceService service;

  public ModernInterfaceController(ModernInterfaceService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
