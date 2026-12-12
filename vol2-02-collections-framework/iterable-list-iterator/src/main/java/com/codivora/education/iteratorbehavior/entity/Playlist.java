package com.codivora.education.iteratorbehavior.entity;

import java.util.Iterator;
import java.util.List;

public class Playlist implements Iterable<String> {
  private final List<String> tracks;

  public Playlist(List<String> tracks) {
    this.tracks = List.copyOf(tracks);
  }

  @Override
  public Iterator<String> iterator() {
    return tracks.iterator();
  }
}
