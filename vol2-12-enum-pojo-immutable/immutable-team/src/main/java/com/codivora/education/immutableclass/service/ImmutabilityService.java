package com.codivora.education.immutableclass.service;

import com.codivora.education.immutableclass.dto.ImmutabilityView;
import com.codivora.education.immutableclass.entity.BrokenTeam;
import com.codivora.education.immutableclass.entity.ImmutableTeam;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ImmutabilityService {
  public ImmutabilityView demonstrate() {
    List<String> source = new ArrayList<>(List.of("A"));
    BrokenTeam broken = new BrokenTeam(source);
    ImmutableTeam immutable = new ImmutableTeam(source);
    source.add("INPUT_MUTATION");
    List<String> brokenAfterInput = List.copyOf(broken.players());
    List<String> immutableAfterInput = immutable.players();
    broken.players().add("ACCESSOR_MUTATION");
    String immutableMutation;
    try {
      immutable.players().add("ACCESSOR_MUTATION");
      immutableMutation = "unexpectedly allowed";
    } catch (UnsupportedOperationException exception) {
      immutableMutation = exception.getClass().getSimpleName();
    }
    return new ImmutabilityView(
        brokenAfterInput,
        List.copyOf(broken.players()),
        immutableAfterInput,
        immutableMutation,
        immutable.players(),
        "final class, private final fields, no setters, copy mutable input, copy or freeze output");
  }
}
