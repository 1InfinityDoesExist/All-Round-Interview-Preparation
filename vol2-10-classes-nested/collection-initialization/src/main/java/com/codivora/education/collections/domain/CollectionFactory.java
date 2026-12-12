package com.codivora.education.collections.domain;

import java.util.HashMap;
import java.util.Map;

public class CollectionFactory {
  private final String owner;

  public CollectionFactory(String owner) {
    this.owner = owner;
  }

  public Map<String, String> doubleBrace() {
    return new HashMap<>() {
      {
        put("a", "1");
        put("b", "2");
        put("owner", owner);
      }
    };
  }

  public Map<String, String> standard() {
    Map<String, String> values = new HashMap<>();
    values.put("a", "1");
    values.put("b", "2");
    values.put("owner", owner);
    return values;
  }

  public Map<String, String> immutable() {
    return Map.of("a", "1", "b", "2", "owner", owner);
  }
}
