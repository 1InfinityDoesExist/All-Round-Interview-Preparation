package com.codivora.education.copyctor.service;

import com.codivora.education.copyctor.domain.MutableProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CopyConstructorService {
  public Map<String, Object> demonstrate() {
    MutableProfile shallowOriginal = new MutableProfile("Asha", new ArrayList<>(List.of("Java")));
    MutableProfile shallowCopy = new MutableProfile(shallowOriginal, false);
    shallowCopy.addSkill("Spring");

    MutableProfile deepOriginal = new MutableProfile("Asha", new ArrayList<>(List.of("Java")));
    MutableProfile deepCopy = new MutableProfile(deepOriginal, true);
    deepCopy.addSkill("Spring");

    return Map.of(
        "shallowCopy",
        Map.of("original", shallowOriginal.getSkills(), "copy", shallowCopy.getSkills()),
        "deepCopy",
        Map.of("original", deepOriginal.getSkills(), "copy", deepCopy.getSkills()));
  }
}
