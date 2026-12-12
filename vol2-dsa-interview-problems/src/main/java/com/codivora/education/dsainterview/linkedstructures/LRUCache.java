package com.codivora.education.dsainterview.linkedstructures;

import java.util.HashMap;
import java.util.Map;

/** Chapter 5, Part 4, Problem 29: LRU Cache. */
public class LRUCache {
  class Node {
    int key, val;
    Node prev, next;

    Node(int k, int v) {
      key = k;
      val = v;
    }
  }

  private final int capacity;
  private final Map<Integer, Node> map;
  private final Node head, tail; // dummy sentinels

  public LRUCache(int capacity) {
    this.capacity = capacity;
    this.map = new HashMap<>();
    head = new Node(0, 0);
    tail = new Node(0, 0);
    head.next = tail;
    tail.prev = head;
  }

  public int get(int key) {
    if (!map.containsKey(key)) return -1;
    Node node = map.get(key);
    remove(node);
    insertToFront(node);
    return node.val;
  }

  public void put(int key, int value) {
    if (map.containsKey(key)) {
      remove(map.get(key));
    }
    if (map.size() == capacity) {
      remove(tail.prev); // evict least recently used
    }
    insertToFront(new Node(key, value));
  }

  private void remove(Node node) {
    map.remove(node.key);
    node.prev.next = node.next;
    node.next.prev = node.prev;
  }

  private void insertToFront(Node node) {
    map.put(node.key, node);
    node.next = head.next;
    node.prev = head;
    head.next.prev = node;
    head.next = node;
  }
}
