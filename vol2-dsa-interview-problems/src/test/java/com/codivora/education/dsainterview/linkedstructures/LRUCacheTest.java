package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LRUCacheTest {

  @Test
  void evictsLeastRecentlyUsedEntryWhenCapacityIsExceeded() {
    LRUCache cache = new LRUCache(2);
    cache.put(1, 1);
    cache.put(2, 2);
    assertThat(cache.get(1)).isEqualTo(1); // access 1, making 2 the LRU entry
    cache.put(3, 3); // evicts key 2
    assertThat(cache.get(2)).isEqualTo(-1);
    cache.put(4, 4); // evicts key 1
    assertThat(cache.get(1)).isEqualTo(-1);
    assertThat(cache.get(3)).isEqualTo(3);
    assertThat(cache.get(4)).isEqualTo(4);
  }

  @Test
  void missingKeyReturnsNegativeOne() {
    LRUCache cache = new LRUCache(1);
    assertThat(cache.get(42)).isEqualTo(-1);
  }

  @Test
  void puttingAnExistingKeyUpdatesItsValueAndRecency() {
    LRUCache cache = new LRUCache(2);
    cache.put(1, 10);
    cache.put(2, 20);
    cache.put(1, 100); // updates value and marks 1 as most recently used
    cache.put(3, 30); // evicts key 2, not key 1
    assertThat(cache.get(1)).isEqualTo(100);
    assertThat(cache.get(2)).isEqualTo(-1);
  }
}
