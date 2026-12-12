package com.codivora.education.distributedcachepattern.cache;

import com.codivora.education.distributedcachepattern.entity.Product;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * One simulated cache-cluster node/shard. A real Redis Cluster or Memcached ring is a set of
 * independent physical processes, each owning a slice of the total keyspace; here each node is just
 * its own {@code ConcurrentHashMap} in the same JVM. What's real is the part the pattern is
 * actually about: a key belongs to exactly one node, and every instance in the fleet that asks for
 * that key gets routed to that same node (see {@link DistributedCacheCluster}) — not "whichever
 * node happened to answer."
 */
public class CacheNode {

  private final String nodeId;
  private final Map<Long, Product> store = new ConcurrentHashMap<>();

  public CacheNode(String nodeId) {
    this.nodeId = nodeId;
  }

  public String getNodeId() {
    return nodeId;
  }

  public Product get(Long key) {
    return store.get(key);
  }

  public void put(Long key, Product value) {
    store.put(key, value);
  }

  public int size() {
    return store.size();
  }
}
