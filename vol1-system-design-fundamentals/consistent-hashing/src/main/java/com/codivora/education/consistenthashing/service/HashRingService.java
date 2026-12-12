package com.codivora.education.consistenthashing.service;

import com.codivora.education.consistenthashing.ConsistentHashRing;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/**
 * Wraps a single, application-wide {@link ConsistentHashRing} of node ids (plain {@code String}
 * names) and tracks which node ids currently exist, so the controller can return a meaningful
 * 404/409 instead of silently no-op-ing on an unknown or duplicate node.
 *
 * <p>150 virtual replicas per physical node is comfortably inside the 100-150 range production
 * systems commonly use to smooth out load distribution across nodes.
 */
@Service
public class HashRingService {
  private static final int VIRTUAL_NODES_PER_PHYSICAL_NODE = 150;

  private final ConsistentHashRing<String> ring =
      new ConsistentHashRing<>(VIRTUAL_NODES_PER_PHYSICAL_NODE);
  private final Set<String> knownNodeIds = ConcurrentHashMap.newKeySet();

  public boolean addNode(String nodeId) {
    if (!knownNodeIds.add(nodeId)) {
      return false;
    }
    ring.addNode(nodeId);
    return true;
  }

  public boolean removeNode(String nodeId) {
    if (!knownNodeIds.remove(nodeId)) {
      return false;
    }
    ring.removeNode(nodeId);
    return true;
  }

  public String lookup(String key) {
    return ring.getNode(key);
  }

  public Set<String> nodeIds() {
    return Set.copyOf(knownNodeIds);
  }
}
