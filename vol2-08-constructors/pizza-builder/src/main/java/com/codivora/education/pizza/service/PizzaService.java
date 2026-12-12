package com.codivora.education.pizza.service;

import com.codivora.education.pizza.domain.Pizza;
import com.codivora.education.pizza.dto.PizzaRequest;
import com.codivora.education.pizza.dto.PizzaResponse;
import org.springframework.stereotype.Service;

@Service
public class PizzaService {
  public PizzaResponse create(PizzaRequest request) {
    Pizza pizza =
        Pizza.builder(request.size())
            .cheese(request.cheese())
            .olives(request.olives())
            .mushrooms(request.mushrooms())
            .build();
    return PizzaResponse.from(pizza);
  }
}
