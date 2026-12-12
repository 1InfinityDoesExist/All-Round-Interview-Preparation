package com.codivora.education.money.controller;

import com.codivora.education.money.service.MoneyService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/money")
public class MoneyController {
  private final MoneyService service;

  public MoneyController(MoneyService service) {
    this.service = service;
  }

  @GetMapping("/plus")
  public Map<String, Object> plus(@RequestParam long left, @RequestParam long right) {
    return service.add(left, right);
  }
}
