package com.codivora.education.pizza.controller;

import com.codivora.education.pizza.dto.PizzaRequest;
import com.codivora.education.pizza.dto.PizzaResponse;
import com.codivora.education.pizza.service.PizzaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pizzas")
public class PizzaController {
  private final PizzaService service;

  public PizzaController(PizzaService service) {
    this.service = service;
  }

  @PostMapping
  public PizzaResponse create(@RequestBody PizzaRequest request) {
    return service.create(request);
  }
}
