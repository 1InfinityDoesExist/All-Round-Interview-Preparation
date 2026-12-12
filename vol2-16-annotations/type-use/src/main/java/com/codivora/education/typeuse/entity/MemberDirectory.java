package com.codivora.education.typeuse.entity;

import com.codivora.education.typeuse.annotation.NonNull;
import java.util.List;

public class MemberDirectory {
  private @NonNull List<@NonNull String> names = List.of("Ada", "Grace");

  public List<String> names() {
    return names;
  }
}
