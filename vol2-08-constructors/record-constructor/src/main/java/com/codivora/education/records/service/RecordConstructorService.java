package com.codivora.education.records.service;

import com.codivora.education.records.domain.NormalizedUser;
import com.codivora.education.records.domain.Range;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class RecordConstructorService {
  public Map<String, Object> create(int lower, int upper, String name) {
    return Map.of(
        "range", new Range(lower, upper),
        "user", new NormalizedUser(name),
        "generatedMembers", "accessors, equals, hashCode, and toString");
  }
}
