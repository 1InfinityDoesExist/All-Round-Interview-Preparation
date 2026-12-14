package com.codivora.education.iterationsafety.service;

import com.codivora.education.iterationsafety.dto.IterationView;
import com.codivora.education.iterationsafety.exception.UnknownIterationModeException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import org.springframework.stereotype.Service;

@Service
public class IterationService {
  private static final List<String> INITIAL =
      List.of("remove-first", "keep-one", "keep-two", "remove-last");

  private final Map<String, Supplier<IterationView>> modes =
      Map.of(
          "unsafe", this::unsafe,
          "iterator", this::iteratorOwned,
          "remove-if", this::removeIf);

  public IterationView demonstrate(String mode) {
    return Optional.ofNullable(modes.get(mode))
        .orElseThrow(() -> new UnknownIterationModeException(mode))
        .get();
  }

  private IterationView unsafe() {
    List<String> values = new ArrayList<>(INITIAL);
    String failure = "none";
    boolean completed = true;
    try {
      for (String value : values) {
        if (value.startsWith("remove")) {
          values.remove(value);
        }
      }
    } catch (ConcurrentModificationException exception) {
      failure = exception.getClass().getSimpleName();
      completed = false;
    }
    return view(
        "unsafe",
        values,
        completed,
        failure,
        "the collection changed behind the enhanced-for iterator");
  }

  private IterationView iteratorOwned() {
    List<String> values = new ArrayList<>(INITIAL);
    Iterator<String> iterator = values.iterator();
    while (iterator.hasNext()) {
      if (iterator.next().startsWith("remove")) {
        iterator.remove();
      }
    }
    return view(
        "iterator",
        values,
        true,
        "none",
        "Iterator.remove changes the collection and synchronizes iterator state");
  }

  private IterationView removeIf() {
    List<String> values = new ArrayList<>(INITIAL);
    values.removeIf(value -> value.startsWith("remove"));
    return view(
        "remove-if", values, true, "none", "removeIf owns the internal traversal and mutation");
  }

  private IterationView view(
      String mode, List<String> values, boolean completed, String failure, String mechanism) {
    return new IterationView(
        mode,
        INITIAL,
        List.copyOf(values),
        completed,
        failure,
        mechanism,
        List.of(
            "enhanced-for uses a hidden Iterator",
            "fail-fast behavior detects structural modification but does not provide thread safety",
            "Iterator.remove and removeIf are safe mutation paths"));
  }
}
