package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class GroupAnagramsTest {

  private static final String[] STRS = {"eat", "tea", "tan", "ate", "nat", "bat"};

  @Test
  void bruteForceGroupsAnagramsTogether() {
    List<List<String>> result = GroupAnagrams.groupAnagramsBrute(STRS);
    assertThat(result)
        .containsExactlyInAnyOrder(
            List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat"));
  }

  @Test
  void canonicalKeyGroupsAnagramsTogether() {
    List<List<String>> result = GroupAnagrams.groupAnagrams(STRS);
    assertThat(result)
        .containsExactlyInAnyOrder(
            List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat"));
  }

  @Test
  void singleStringFormsItsOwnGroup() {
    List<List<String>> result = GroupAnagrams.groupAnagrams(new String[] {"a"});
    assertThat(result).containsExactly(List.of("a"));
  }
}
