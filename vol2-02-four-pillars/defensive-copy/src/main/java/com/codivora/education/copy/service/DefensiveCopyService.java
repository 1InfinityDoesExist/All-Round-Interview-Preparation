package com.codivora.education.copy.service;

import com.codivora.education.copy.domain.LeakingTeam;
import com.codivora.education.copy.domain.SafeTeam;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class DefensiveCopyService {
  public Map<String, Object> demonstrate() {
    List<String> leakingInput = new ArrayList<>(List.of("Ravi", "Priya"));
    LeakingTeam leakingTeam = new LeakingTeam(leakingInput);
    leakingTeam.getPlayers().clear();

    List<String> safeInput = new ArrayList<>(List.of("Ravi", "Priya"));
    SafeTeam safeTeam = new SafeTeam(safeInput);
    safeInput.clear();
    String mutationResult;
    try {
      safeTeam.getPlayers().clear();
      mutationResult = "unexpected success";
    } catch (UnsupportedOperationException exception) {
      mutationResult = "rejected";
    }

    return Map.of(
        "leakingScenario",
        Map.of("roster", leakingTeam.getPlayers(), "externalMutationSucceeded", true),
        "safeScenario",
        Map.of(
            "roster",
            safeTeam.getPlayers(),
            "inputMutationAffectedTeam",
            false,
            "outputMutation",
            mutationResult));
  }
}
