package com.codivora.education.threadlocal.controller;

import com.codivora.education.threadlocal.service.ThreadLocalCleanupService;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/threadlocal")
public class ThreadLocalCleanupController {
  private final ThreadLocalCleanupService service;

  public ThreadLocalCleanupController(ThreadLocalCleanupService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() throws ExecutionException, InterruptedException {
    return service.demonstrate();
  }
}
