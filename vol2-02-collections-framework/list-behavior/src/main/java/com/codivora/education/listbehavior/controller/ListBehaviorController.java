package com.codivora.education.listbehavior.controller;

import com.codivora.education.listbehavior.dto.ListBehaviorView;
import com.codivora.education.listbehavior.service.ListBehaviorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lists")
public class ListBehaviorController {
  private final ListBehaviorService service;

  public ListBehaviorController(ListBehaviorService service) {
    this.service = service;
  }

  @GetMapping
  public ListBehaviorView demonstrate() {
    return service.demonstrate();
  }
}
