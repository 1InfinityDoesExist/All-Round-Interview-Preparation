package com.codivora.education.copyctor.domain;

import java.util.ArrayList;
import java.util.List;

public final class MutableProfile {
  private final String name;
  private final List<String> skills;

  public MutableProfile(String name, List<String> skills) {
    this.name = name;
    this.skills = skills;
  }

  public MutableProfile(MutableProfile source, boolean deepCopy) {
    this.name = source.name;
    this.skills = deepCopy ? new ArrayList<>(source.skills) : source.skills;
  }

  public void addSkill(String skill) {
    skills.add(skill);
  }

  public List<String> getSkills() {
    return List.copyOf(skills);
  }
}
