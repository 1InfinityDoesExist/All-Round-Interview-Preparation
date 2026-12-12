package com.codivora.education.bidirectional.service;

import com.codivora.education.bidirectional.domain.Child;
import com.codivora.education.bidirectional.domain.Parent;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class BidirectionalLinkService {
  public Map<String, Object> demonstrate() {
    Parent inconsistentParent = new Parent("inconsistent");
    Child orphanedBackReference = new Child("child-one");
    inconsistentParent.addChildIncorrectly(orphanedBackReference);

    Parent consistentParent = new Parent("consistent");
    Child linkedChild = new Child("child-two");
    consistentParent.addChild(linkedChild);

    Map<String, Object> incorrect = new LinkedHashMap<>();
    incorrect.put("parentChildCount", inconsistentParent.childCount());
    incorrect.put("childParent", orphanedBackReference.parentName());
    incorrect.put("consistent", false);

    return Map.of(
        "incorrectScenario",
        incorrect,
        "correctScenario",
        Map.of(
            "parentChildCount", consistentParent.childCount(),
            "child", linkedChild.name(),
            "childParent", linkedChild.parentName(),
            "consistent", true));
  }
}
