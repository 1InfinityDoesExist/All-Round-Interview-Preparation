package com.codivora.education.immutableclass.entity;

import java.util.List;

public final class BrokenTeam {
  private final List<String> players;

  public BrokenTeam(List<String> players) {
    this.players = players;
  }

  public List<String> players() {
    return players;
  }
}
