package com.codivora.education.arrays.service;

import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ArrayAliasingService {
  public Map<String, Object> demonstrate() {
    int[] originalAliased = {1, 2, 3};
    int[] alias = originalAliased;
    alias[0] = 9;

    int[] originalCopied = {1, 2, 3};
    int[] copy = Arrays.copyOf(originalCopied, originalCopied.length);
    copy[0] = 9;

    return Map.of(
        "aliasScenario",
        Map.of(
            "sameArray", originalAliased == alias,
            "original", originalAliased,
            "alias", alias),
        "copyScenario",
        Map.of(
            "sameArray", originalCopied == copy,
            "original", originalCopied,
            "copy", copy));
  }
}
