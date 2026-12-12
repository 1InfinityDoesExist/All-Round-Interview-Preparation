package com.codivora.education.copy.domain;

import java.util.List;

public final class SafeTeam {
  private final List<String> players;

  public SafeTeam(List<String> players) {
    this.players = List.copyOf(players);
  }

  public List<String> getPlayers() {
    return List.copyOf(players);
  }
}
