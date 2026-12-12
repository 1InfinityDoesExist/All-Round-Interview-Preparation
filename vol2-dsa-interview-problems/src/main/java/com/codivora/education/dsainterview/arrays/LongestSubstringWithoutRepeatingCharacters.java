package com.codivora.education.dsainterview.arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Chapter 5, Part 2, Problem 10: Longest Substring Without Repeating Characters. */
public class LongestSubstringWithoutRepeatingCharacters {

  public static int lengthOfLongestSubstringBrute(String s) {
    int n = s.length(), maxLen = 0;
    for (int i = 0; i < n; i++) {
      Set<Character> seen = new HashSet<>();
      for (int j = i; j < n; j++) {
        if (seen.contains(s.charAt(j))) break;
        seen.add(s.charAt(j));
        maxLen = Math.max(maxLen, j - i + 1);
      }
    }
    return maxLen;
  }

  public static int lengthOfLongestSubstring(String s) {
    Map<Character, Integer> lastSeen = new HashMap<>();
    int left = 0, maxLen = 0;

    for (int right = 0; right < s.length(); right++) {
      char c = s.charAt(right);
      if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
        left = lastSeen.get(c) + 1;
      }
      lastSeen.put(c, right);
      maxLen = Math.max(maxLen, right - left + 1);
    }
    return maxLen;
  }
}
