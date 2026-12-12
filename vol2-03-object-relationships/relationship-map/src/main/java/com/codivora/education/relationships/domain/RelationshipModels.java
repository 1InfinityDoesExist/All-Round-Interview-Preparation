package com.codivora.education.relationships.domain;

import java.math.BigDecimal;
import java.util.List;

public final class RelationshipModels {
  private RelationshipModels() {}

  public static class Animal {
    public String eat() {
      return "animal eats";
    }
  }

  public static final class Dog extends Animal {
    public String bark() {
      return "dog barks";
    }
  }

  public static final class Car {
    public String start() {
      return "car started";
    }
  }

  public static final class Driver {
    private final Car car;

    public Driver(Car car) {
      this.car = car;
    }

    public String drive() {
      return car.start();
    }
  }

  public record Player(String name) {}

  public static final class Team {
    private final List<Player> players;

    public Team(List<Player> players) {
      this.players = List.copyOf(players);
    }

    public int size() {
      return players.size();
    }
  }

  public record Room(String name) {}

  public static final class House {
    private final Room room = new Room("living-room");

    public Room room() {
      return room;
    }
  }

  @FunctionalInterface
  public interface PaymentGateway {
    String charge(BigDecimal total);
  }

  public static final class OrderService {
    public String checkout(PaymentGateway gateway, BigDecimal total) {
      return gateway.charge(total);
    }
  }
}
