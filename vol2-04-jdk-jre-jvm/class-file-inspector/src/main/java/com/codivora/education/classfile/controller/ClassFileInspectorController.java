package com.codivora.education.classfile.controller;

import com.codivora.education.classfile.service.ClassFileInspectorService;
import java.io.IOException;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/class-file")
public class ClassFileInspectorController {
  private final ClassFileInspectorService service;

  public ClassFileInspectorController(ClassFileInspectorService service) {
    this.service = service;
  }

  @GetMapping("/header")
  public Map<String, Object> header() throws IOException {
    return service.inspect();
  }

  @GetMapping("/invalid-magic")
  public Map<String, Object> invalidMagic() throws IOException {
    return service.rejectInvalidMagic();
  }
}
