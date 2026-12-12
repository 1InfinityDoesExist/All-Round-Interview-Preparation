package com.codivora.education.pizza.dto;

import com.codivora.education.pizza.domain.Pizza;

public record PizzaResponse(int size, boolean cheese, boolean olives, boolean mushrooms) {
  public static PizzaResponse from(Pizza pizza) {
    return new PizzaResponse(
        pizza.getSize(), pizza.hasCheese(), pizza.hasOlives(), pizza.hasMushrooms());
  }
}
