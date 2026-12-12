package com.codivora.education.wrappers.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class WrapperCacheService {
  public Map<String, Object> demonstrate() {
    Integer smallLeft = 127;
    Integer smallRight = 127;
    Integer largeLeft = 200;
    Integer largeRight = 200;
    Long longLeft = 127L;
    Long longRight = 127L;
    Double doubleLeft = 1.0;
    Double doubleRight = 1.0;
    return Map.of(
        "integerInsideCache",
        comparison(smallLeft, smallRight),
        "integerOutsideCache",
        comparison(largeLeft, largeRight),
        "longInsideCache",
        comparison(longLeft, longRight),
        "doubleNotCached",
        comparison(doubleLeft, doubleRight),
        "rule",
        "Use equals for wrapper values; identity is an implementation detail");
  }

  private Map<String, Boolean> comparison(Object left, Object right) {
    return Map.of("identityEqual", left == right, "valueEqual", left.equals(right));
  }
}
