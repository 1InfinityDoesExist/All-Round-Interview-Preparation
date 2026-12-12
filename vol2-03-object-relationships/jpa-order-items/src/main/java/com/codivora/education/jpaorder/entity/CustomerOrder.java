package com.codivora.education.jpaorder.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer_orders")
public class CustomerOrder {
  @Id @GeneratedValue private Long id;

  @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
  private final List<LineItem> items = new ArrayList<>();

  protected CustomerOrder() {}

  public static CustomerOrder create() {
    return new CustomerOrder();
  }

  public void addItem(LineItem item) {
    items.add(item);
    item.attachTo(this);
  }

  public void removeItem(long itemId) {
    items.removeIf(item -> item.getId() == itemId);
  }

  public Long getId() {
    return id;
  }

  public List<LineItem> getItems() {
    return List.copyOf(items);
  }
}
