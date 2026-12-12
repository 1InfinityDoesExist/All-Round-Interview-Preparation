package com.codivora.education.chaining.domain;

public class OwnedResource {
  private final String owner;

  protected OwnedResource(String owner) {
    if (owner == null || owner.isBlank()) {
      throw new IllegalArgumentException("owner is required");
    }
    this.owner = owner;
  }

  public String getOwner() {
    return owner;
  }
}
