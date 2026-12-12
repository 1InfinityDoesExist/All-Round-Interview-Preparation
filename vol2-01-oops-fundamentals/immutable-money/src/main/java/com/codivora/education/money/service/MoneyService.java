package com.codivora.education.money.service;

import com.codivora.education.money.domain.Money;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class MoneyService {
  public Map<String, Object> add(long left, long right) {
    Money original = new Money(left);
    Money result = original.plus(new Money(right));
    return Map.of(
        "original",
        original,
        "result",
        result,
        "sameInstance",
        original == result,
        "explanation",
        "An immutable value returns a new object and leaves the original unchanged");
  }
}
