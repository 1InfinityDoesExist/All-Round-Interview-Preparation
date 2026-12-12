package com.codivora.education.distributedcachepattern.cache;

import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Stands in for a sharded Redis Cluster / Memcached ring: a fixed set of partitions, plus a
 * deterministic hash-based rule for which partition owns a given key — exactly what a real
 * cluster's key-to-slot hashing does, just without the network hop. Real clusters usually use
 * consistent hashing with virtual nodes so that adding or removing a physical node only reshuffles
 * a small fraction of keys; this uses the simplest version of the same underlying idea (key hash
 * modulo partition count), because the property this module demonstrates is "the same key always
 * lands on the same partition, and every caller can compute that routing independently," not
 * rebalancing mechanics.
 */
@Component
public class DistributedCacheCluster {

  private final List<CacheNode> nodes =
      List.of(new CacheNode("node-A"), new CacheNode("node-B"), new CacheNode("node-C"));

  /**
   * Deterministic routing: the same key always hashes to the same partition, on every call, from
   * every caller — there is no "which node happens to have it" ambiguity.
   */
  public CacheNode partitionFor(Long key) {
    int index = Math.floorMod(key.hashCode(), nodes.size());
    return nodes.get(index);
  }

  public List<CacheNode> allNodes() {
    return nodes;
  }
}
