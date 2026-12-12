package com.codivora.education.dsainterview.treesgraphs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Chapter 5, Part 5, Problem 39: Graph Traversal - Connected Components (Union-Find) and Cycle
 * Detection in a Directed Graph (3-color DFS).
 */
public class GraphConnectedComponentsAndCycleDetection {

  public static class DSU {
    int[] parent, rank;

    public DSU(int n) {
      parent = new int[n];
      rank = new int[n];
      for (int i = 0; i < n; i++) parent[i] = i;
    }

    public int find(int a) {
      while (parent[a] != a) {
        parent[a] = parent[parent[a]]; // path compression
        a = parent[a];
      }
      return a;
    }

    public boolean union(int a, int b) {
      int ra = find(a), rb = find(b);
      if (ra == rb) return false;
      if (rank[ra] < rank[rb]) {
        int t = ra;
        ra = rb;
        rb = t;
      }
      parent[rb] = ra;
      if (rank[ra] == rank[rb]) rank[ra]++;
      return true;
    }
  }

  public static int countComponents(int n, int[][] edges) {
    DSU dsu = new DSU(n);
    for (int[] edge : edges) {
      dsu.union(edge[0], edge[1]);
    }
    Set<Integer> roots = new HashSet<>();
    for (int i = 0; i < n; i++) {
      roots.add(dsu.find(i));
    }
    return roots.size();
  }

  public static boolean hasCycle(Map<Integer, List<Integer>> adj, int numNodes) {
    int[] state = new int[numNodes]; // 0 = unvisited, 1 = visiting, 2 = done

    for (int node = 0; node < numNodes; node++) {
      if (state[node] == 0 && dfs(node, adj, state)) return true;
    }
    return false;
  }

  private static boolean dfs(int u, Map<Integer, List<Integer>> adj, int[] state) {
    state[u] = 1;
    for (int v : adj.getOrDefault(u, new ArrayList<>())) {
      if (state[v] == 1) return true; // found a back-edge -> cycle
      if (state[v] == 0 && dfs(v, adj, state)) return true;
    }
    state[u] = 2;
    return false;
  }
}
