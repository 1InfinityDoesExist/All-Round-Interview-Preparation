package com.codivora.education.relationships.service;

import com.codivora.education.relationships.domain.RelationshipModels.Car;
import com.codivora.education.relationships.domain.RelationshipModels.Dog;
import com.codivora.education.relationships.domain.RelationshipModels.Driver;
import com.codivora.education.relationships.domain.RelationshipModels.House;
import com.codivora.education.relationships.domain.RelationshipModels.OrderService;
import com.codivora.education.relationships.domain.RelationshipModels.Player;
import com.codivora.education.relationships.domain.RelationshipModels.Team;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class RelationshipDemoService {
  public Map<String, Object> demonstrate() {
    Dog dog = new Dog();
    Player sharedPlayer = new Player("Asha");
    Team team = new Team(List.of(sharedPlayer));
    House house = new House();
    OrderService orderService = new OrderService();
    return Map.of(
        "isA",
            Map.of("relationship", "Dog extends Animal", "result", dog.eat() + "; " + dog.bark()),
        "association",
            Map.of("relationship", "Driver has Car", "result", new Driver(new Car()).drive()),
        "aggregation",
            Map.of(
                "relationship",
                "Team receives shared Player",
                "teamSize",
                team.size(),
                "player",
                sharedPlayer),
        "composition", Map.of("relationship", "House creates Room", "room", house.room()),
        "dependency",
            Map.of(
                "relationship",
                "OrderService temporarily uses PaymentGateway",
                "result",
                orderService.checkout(total -> "charged " + total, new BigDecimal("499.00"))));
  }
}
