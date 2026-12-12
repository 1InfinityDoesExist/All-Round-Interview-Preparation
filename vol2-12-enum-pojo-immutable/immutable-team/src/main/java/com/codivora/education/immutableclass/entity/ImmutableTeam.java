package com.codivora.education.immutableclass.entity;

import java.util.ArrayList;
import java.util.List;

public final class ImmutableTeam {
  private final List<String> players;

  public ImmutableTeam(List<String> players) {
    this.players = new ArrayList<>(players);
  }

  public List<String> players() {
    return List.copyOf(players);
  }
}
