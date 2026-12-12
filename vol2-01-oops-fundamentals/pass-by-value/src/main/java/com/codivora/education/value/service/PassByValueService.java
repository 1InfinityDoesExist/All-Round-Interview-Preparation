package com.codivora.education.value.service;

import com.codivora.education.value.domain.MutableAccount;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class PassByValueService {
  public Map<String, Object> demonstrate() {
    MutableAccount account = new MutableAccount(5000);
    mutate(account);
    int afterMutation = account.getBalance();
    reassign(account);
    int afterReassignment = account.getBalance();
    return Map.of(
        "rule",
        "Java copies the reference value",
        "mutationScenario",
        Map.of("result", afterMutation, "visibleToCaller", true),
        "reassignmentScenario",
        Map.of("result", afterReassignment, "visibleToCaller", false));
  }

  private void mutate(MutableAccount account) {
    account.deposit(500);
  }

  private void reassign(MutableAccount account) {
    account = new MutableAccount(0);
    account.deposit(100);
  }
}
