package com.codivora.education.dsainterview.hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Chapter 5, Part 3, Problem 13: Group Anagrams. */
public class GroupAnagrams {

  public static List<List<String>> groupAnagramsBrute(String[] strs) {
    List<List<String>> res = new ArrayList<>();
    boolean[] visited = new boolean[strs.length];

    for (int i = 0; i < strs.length; i++) {
      if (visited[i]) continue;
      List<String> group = new ArrayList<>();
      group.add(strs[i]);
      visited[i] = true;
      for (int j = i + 1; j < strs.length; j++) {
        if (!visited[j] && isAnagram(strs[i], strs[j])) {
          group.add(strs[j]);
          visited[j] = true;
        }
      }
      res.add(group);
    }
    return res;
  }

  private static boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) return false;
    int[] count = new int[26];
    for (int i = 0; i < s.length(); i++) {
      count[s.charAt(i) - 'a']++;
      count[t.charAt(i) - 'a']--;
    }
    for (int c : count) if (c != 0) return false;
    return true;
  }

  public static List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();

    for (String str : strs) {
      char[] chars = str.toCharArray();
      Arrays.sort(chars);
      String key = new String(chars);
      map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
    }
    return new ArrayList<>(map.values());
  }
}
