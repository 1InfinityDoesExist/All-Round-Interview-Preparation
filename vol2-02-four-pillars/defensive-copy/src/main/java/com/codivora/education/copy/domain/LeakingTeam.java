package com.codivora.education.copy.domain;

import java.util.List;

public final class LeakingTeam {
  private final List<String> players;

  public LeakingTeam(List<String> players) {
    this.players = players;
  }

  public List<String> getPlayers() {
    return players;
  }
}
