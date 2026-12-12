package com.codivora.education.leaks.entity;

public record EventSubscriber(String name) {
  public String receive(String event) {
    return name + " received " + event;
  }
}
