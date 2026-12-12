package com.codivora.education.hashmapkeys.service;

import com.codivora.education.hashmapkeys.dto.HashMapKeyView;
import com.codivora.education.hashmapkeys.entity.CollidingKey;
import com.codivora.education.hashmapkeys.entity.MutableUserKey;
import com.codivora.education.hashmapkeys.entity.StableUserKey;
import com.codivora.education.hashmapkeys.exception.UnknownKeyModeException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class HashMapKeyService {
  public HashMapKeyView demonstrate(String mode) {
    if (!List.of("immutable", "mutable").contains(mode)) {
      throw new UnknownKeyModeException(mode);
    }

    LookupResult lookup = "mutable".equals(mode) ? mutableLookup() : immutableLookup();

    Map<StableUserKey, String> equalityMap = new HashMap<>();
    equalityMap.put(new StableUserKey(1, "Ravi"), "first");
    equalityMap.put(new StableUserKey(1, "Ravi"), "replacement");

    Map<CollidingKey, String> collisionMap = new HashMap<>();
    collisionMap.put(new CollidingKey(1), "one");
    collisionMap.put(new CollidingKey(2), "two");

    Map<String, String> nullableMap = new HashMap<>();
    nullableMap.put(null, "accepted");

    return new HashMapKeyView(
        mode,
        lookup.before(),
        lookup.after(),
        equalityMap.size(),
        equalityMap.get(new StableUserKey(1, "Ravi")),
        collisionMap.size() == 2,
        "accepted".equals(nullableMap.get(null)),
        concurrentNullFailure(),
        List.of(
            "hashCode selects a bucket and equals selects an entry inside that bucket",
            "equal keys replace a value while unequal colliding keys coexist",
            "mutating hash-participating key state makes an existing entry unreachable",
            "HashMap permits one null key while ConcurrentHashMap rejects nulls"));
  }

  private LookupResult immutableLookup() {
    StableUserKey key = new StableUserKey(7, "Ravi");
    Map<StableUserKey, String> balances = new HashMap<>();
    balances.put(key, "5000");
    return new LookupResult(balances.get(key), balances.get(new StableUserKey(7, "Ravi")));
  }

  private LookupResult mutableLookup() {
    MutableUserKey key = new MutableUserKey(7, "Ravi");
    Map<MutableUserKey, String> balances = new HashMap<>();
    balances.put(key, "5000");
    String before = balances.get(key);
    key.rename("Ravi2");
    return new LookupResult(before, balances.get(key));
  }

  private String concurrentNullFailure() {
    try {
      new ConcurrentHashMap<String, String>().put(null, "rejected");
      return "no failure";
    } catch (NullPointerException exception) {
      return exception.getClass().getSimpleName();
    }
  }

  private record LookupResult(String before, String after) {}
}
