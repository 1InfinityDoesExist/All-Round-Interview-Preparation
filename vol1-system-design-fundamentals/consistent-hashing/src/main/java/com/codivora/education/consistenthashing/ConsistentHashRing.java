package com.codivora.education.consistenthashing;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.IntStream;

/**
 * A textbook consistent hash ring. Both physical nodes and lookup keys are hashed into the same
 * numeric space (a {@code long}); a key belongs to whichever node's hash is the next one at or
 * after the key's hash, walking "clockwise" around the ring, wrapping back to the smallest hash in
 * the ring once the walk runs past the largest one.
 *
 * <p>Each physical node is actually placed on the ring many times over ({@code virtualNodeCount}
 * replicas, e.g. "node-A#0".."node-A#149"), not just once. With only a handful of physical nodes
 * hashed to a single point each, pure chance can give one node a disproportionately large arc of
 * the ring (and therefore a disproportionate share of traffic). Scattering many small virtual
 * replicas per physical node around the ring smooths that out — the law of large numbers takes over
 * and every physical node ends up owning a roughly even, proportional share of the keyspace. It
 * also means that when a node joins or leaves, the resulting key movement is spread thinly across
 * many neighboring physical nodes instead of dumped entirely onto one.
 *
 * <p>Backed by a plain {@link TreeMap}, guarded by {@code synchronized} methods so the ring can be
 * safely read and mutated from multiple HTTP request threads at once (a {@code TreeMap} is not
 * thread-safe on its own).
 */
public class ConsistentHashRing<T> {
  private final int virtualNodeCount;
  private final TreeMap<Long, T> ring = new TreeMap<>();

  public ConsistentHashRing(int virtualNodeCount) {
    if (virtualNodeCount <= 0) {
      throw new IllegalArgumentException("virtualNodeCount must be positive");
    }
    this.virtualNodeCount = virtualNodeCount;
  }

  /** Places {@code virtualNodeCount} replicas of {@code node} onto the ring. */
  public synchronized void addNode(T node) {
    IntStream.range(0, virtualNodeCount)
        .forEach(replica -> ring.put(hash(virtualNodeKey(node, replica)), node));
  }

  /** Removes every replica of {@code node} from the ring. */
  public synchronized void removeNode(T node) {
    IntStream.range(0, virtualNodeCount)
        .forEach(replica -> ring.remove(hash(virtualNodeKey(node, replica))));
  }

  /**
   * Hashes {@code key} onto the ring and returns the node owning it: the node at the next hash
   * at-or-after the key's hash, wrapping around to the first entry in the ring if the key's hash is
   * past every node's hash. Returns {@code null} if the ring has no nodes.
   */
  public synchronized T getNode(String key) {
    if (ring.isEmpty()) {
      return null;
    }
    long hash = hash(key);
    Map.Entry<Long, T> entry = ring.ceilingEntry(hash);
    if (entry == null) {
      entry = ring.firstEntry();
    }
    return entry.getValue();
  }

  public synchronized int size() {
    return ring.size();
  }

  private String virtualNodeKey(T node, int replica) {
    return node.toString() + "#" + replica;
  }

  /** MD5-hashes {@code input} and folds the first 8 bytes of the digest into a {@code long}. */
  private long hash(String input) {
    try {
      MessageDigest digest = MessageDigest.getInstance("MD5");
      byte[] bytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
      long result = 0;
      for (int i = 0; i < Long.BYTES; i++) {
        result = (result << 8) | (bytes[i] & 0xFFL);
      }
      return result;
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("MD5 algorithm not available", e);
    }
  }
}
