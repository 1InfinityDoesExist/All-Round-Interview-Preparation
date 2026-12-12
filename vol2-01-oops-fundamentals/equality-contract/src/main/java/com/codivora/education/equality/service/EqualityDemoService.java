package com.codivora.education.equality.service;

import com.codivora.education.equality.domain.BrokenPoint;
import com.codivora.education.equality.domain.CorrectPoint;
import com.codivora.education.equality.domain.MutablePoint;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EqualityDemoService {
  public Map<String, Object> demonstrate() {
    Map<CorrectPoint, String> correctMap = new HashMap<>();
    correctMap.put(new CorrectPoint(2, 3), "found");

    Map<BrokenPoint, String> brokenMap = new HashMap<>();
    BrokenPoint brokenStored = new BrokenPoint(2, 3);
    BrokenPoint brokenLookup = new BrokenPoint(2, 3);
    brokenMap.put(brokenStored, "unreachable through equal key");

    Map<MutablePoint, String> mutableMap = new HashMap<>();
    MutablePoint mutableKey = new MutablePoint(2, 3);
    mutableMap.put(mutableKey, "lost after mutation");
    mutableKey.moveX(9);

    Map<String, Object> missingHashCode = new LinkedHashMap<>();
    missingHashCode.put("equalKeys", brokenStored.equals(brokenLookup));
    missingHashCode.put("lookupResult", brokenMap.get(brokenLookup));

    Map<String, Object> mutableKeyResult = new LinkedHashMap<>();
    mutableKeyResult.put("sameObject", true);
    mutableKeyResult.put("lookupResult", mutableMap.get(mutableKey));

    return Map.of(
        "correctScenario",
        Map.of("equalKeys", true, "lookupResult", correctMap.get(new CorrectPoint(2, 3))),
        "missingHashCodeScenario",
        missingHashCode,
        "mutableKeyScenario",
        mutableKeyResult);
  }
}
