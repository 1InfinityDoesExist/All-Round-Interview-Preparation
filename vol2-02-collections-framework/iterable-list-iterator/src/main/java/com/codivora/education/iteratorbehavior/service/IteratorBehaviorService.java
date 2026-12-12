package com.codivora.education.iteratorbehavior.service;

import com.codivora.education.iteratorbehavior.dto.IteratorBehaviorView;
import com.codivora.education.iteratorbehavior.entity.Playlist;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.springframework.stereotype.Service;

@Service
public class IteratorBehaviorService {
  public IteratorBehaviorView demonstrate() {
    Playlist playlist = new Playlist(List.of("intro", "lesson", "summary"));
    List<String> enhancedForTraversal = new ArrayList<>();
    for (String track : playlist) {
      enhancedForTraversal.add(track);
    }

    List<String> editable = new ArrayList<>(List.of("alpha", "gamma"));
    ListIterator<String> editor = editable.listIterator();
    editor.next();
    editor.set("ALPHA");
    editor.add("beta");
    int nextIndex = editor.nextIndex();
    int previousIndex = editor.previousIndex();

    List<String> backward = new ArrayList<>();
    ListIterator<String> reverse = editable.listIterator(editable.size());
    while (reverse.hasPrevious()) {
      backward.add(reverse.previous());
    }

    return new IteratorBehaviorView(
        List.copyOf(enhancedForTraversal),
        List.copyOf(editable),
        List.copyOf(backward),
        nextIndex,
        previousIndex,
        List.of(
            "Iterable supplies iterator and therefore enables enhanced-for",
            "enhanced-for over a collection is compiled into Iterator calls",
            "ListIterator supports forward and backward traversal",
            "ListIterator set and add safely edit the list while preserving cursor state"));
  }
}
