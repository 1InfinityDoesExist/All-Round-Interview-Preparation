package com.codivora.education.decimal.controller;

import com.codivora.education.decimal.dto.MoneyAdditionRequest;
import com.codivora.education.decimal.service.DecimalMoneyService;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/money")
public class DecimalMoneyController {
  private final DecimalMoneyService service;

  public DecimalMoneyController(DecimalMoneyService service) {
    this.service = service;
  }

  @PostMapping("/add")
  public Map<String, Object> add(@RequestBody MoneyAdditionRequest request) {
    return service.add(request);
  }
}
