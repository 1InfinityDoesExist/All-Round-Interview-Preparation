package com.codivora.education.listbehavior.service;

import com.codivora.education.listbehavior.dto.ListBehaviorView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ListBehaviorService {
  public ListBehaviorView demonstrate() {
    List<Integer> removeByIndex = new ArrayList<>(List.of(1, 2, 3, 2));
    removeByIndex.remove(2);
    List<Integer> removeByValue = new ArrayList<>(List.of(1, 2, 3, 2));
    removeByValue.remove(Integer.valueOf(2));

    List<String> fixedSize = Arrays.asList("alpha", "beta");
    String fixedSizeFailure = addAndCapture(fixedSize);

    List<String> backing = new ArrayList<>(List.of("alpha", "beta"));
    List<String> unmodifiableView = Collections.unmodifiableList(backing);
    List<String> immutableCopy = List.copyOf(backing);
    backing.add("gamma");

    List<String> declaredAsInterface = new ArrayList<>();
    return new ListBehaviorView(
        List.class.getSimpleName(),
        declaredAsInterface.getClass().getSimpleName(),
        List.copyOf(removeByIndex),
        List.copyOf(removeByValue),
        fixedSizeFailure,
        List.copyOf(unmodifiableView),
        immutableCopy,
        List.of(
            "remove(int) selects an index while remove(Object) selects a value",
            "Arrays.asList is fixed-size",
            "an unmodifiable wrapper is a view of its mutable backing list",
            "List.copyOf creates an independent immutable snapshot",
            "declare the List contract and choose the implementation at construction"));
  }

  private String addAndCapture(List<String> values) {
    try {
      values.add("gamma");
      return "no failure";
    } catch (UnsupportedOperationException exception) {
      return exception.getClass().getSimpleName();
    }
  }
}
