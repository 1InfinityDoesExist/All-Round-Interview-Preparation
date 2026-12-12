package com.codivora.education.memoryinspector.controller;

import com.codivora.education.memoryinspector.dto.JvmMemorySnapshot;
import com.codivora.education.memoryinspector.dto.MemoryRegionView;
import com.codivora.education.memoryinspector.service.MemoryInspectorService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/memory")
public class MemoryInspectorController {
  private final MemoryInspectorService service;

  public MemoryInspectorController(MemoryInspectorService service) {
    this.service = service;
  }

  @GetMapping("/snapshot")
  public JvmMemorySnapshot snapshot() {
    return service.snapshot();
  }

  @GetMapping("/regions")
  public List<MemoryRegionView> regions() {
    return service.regions();
  }

  @GetMapping("/regions/{name}")
  public MemoryRegionView region(@PathVariable String name) {
    return service.region(name);
  }
}
