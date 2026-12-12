package com.codivora.education.deeprecord.entity;

import java.util.List;

public record DeepTeam(String name, List<String> players) {
  public DeepTeam {
    players = List.copyOf(players);
  }

  @Override
  public List<String> players() {
    return List.copyOf(players);
  }
}
