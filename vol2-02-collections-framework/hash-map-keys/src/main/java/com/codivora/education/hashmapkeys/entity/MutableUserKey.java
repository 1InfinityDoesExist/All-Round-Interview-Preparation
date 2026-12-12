package com.codivora.education.hashmapkeys.entity;

import java.util.Objects;

public class MutableUserKey {
  private final long id;
  private String name;

  public MutableUserKey(long id, String name) {
    this.id = id;
    this.name = name;
  }

  public void rename(String name) {
    this.name = name;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof MutableUserKey key)) {
      return false;
    }
    return id == key.id && Objects.equals(name, key.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name);
  }
}
