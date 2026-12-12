package com.codivora.education.nplus1buggy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

// "user" is a reserved word in H2's SQL grammar, so the table needs an explicit non-reserved name.
@Entity
@Table(name = "app_user")
public class User {
  @Id @GeneratedValue private Long id;
  private String name;

  // No fetch attribute given -> this takes the JPA-spec default for @OneToMany, which is LAZY.
  // That default is exactly what makes the bug possible: the collection is not loaded until
  // something calls getOrders() on a managed User.
  @OneToMany(mappedBy = "user")
  private List<Order> orders = new ArrayList<>();

  protected User() {}

  public User(String name) {
    this.name = name;
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public List<Order> getOrders() {
    return orders;
  }
}
