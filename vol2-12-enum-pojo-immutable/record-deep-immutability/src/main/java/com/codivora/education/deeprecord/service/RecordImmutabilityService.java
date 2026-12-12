package com.codivora.education.deeprecord.service;

import com.codivora.education.deeprecord.dto.RecordImmutabilityView;
import com.codivora.education.deeprecord.entity.DeepTeam;
import com.codivora.education.deeprecord.entity.ShallowTeam;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RecordImmutabilityService {
  public RecordImmutabilityView demonstrate() {
    List<String> shallowSource = new ArrayList<>(List.of("A"));
    List<String> deepSource = new ArrayList<>(List.of("A"));
    ShallowTeam shallow = new ShallowTeam("Reds", shallowSource);
    DeepTeam deep = new DeepTeam("Blues", deepSource);
    shallowSource.add("INPUT_MUTATION");
    deepSource.add("INPUT_MUTATION");
    List<String> shallowAfterInput = List.copyOf(shallow.players());
    List<String> deepAfterInput = deep.players();
    shallow.players().add("ACCESSOR_MUTATION");
    String deepMutation;
    try {
      deep.players().add("ACCESSOR_MUTATION");
      deepMutation = "unexpectedly allowed";
    } catch (UnsupportedOperationException exception) {
      deepMutation = exception.getClass().getSimpleName();
    }
    return new RecordImmutabilityView(
        shallowAfterInput,
        List.copyOf(shallow.players()),
        deepAfterInput,
        deepMutation,
        deep.players(),
        "record components freeze references, so mutable components still require defensive"
            + " copies");
  }
}
