package com.codivora.education.orderedmaps.service;

import com.codivora.education.orderedmaps.dto.OrderedMapView;
import com.codivora.education.orderedmaps.entity.LruCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import org.springframework.stereotype.Service;

@Service
public class OrderedMapService {
  public OrderedMapView demonstrate(int requestedHour) {
    TreeMap<Integer, String> slots = new TreeMap<>();
    slots.put(9, "Room A");
    slots.put(11, "Room B");
    slots.put(14, "Room C");

    LruCache<String, String> cache = new LruCache<>(3);
    cache.put("A", "alpha");
    cache.put("B", "beta");
    cache.put("C", "gamma");
    cache.get("A");
    cache.put("D", "delta");

    return new OrderedMapView(
        requestedHour,
        slots.floorKey(requestedHour),
        slots.ceilingKey(requestedHour),
        List.copyOf(slots.subMap(9, true, 14, false).keySet()),
        new LinkedHashMap<>(cache),
        "B",
        nullKeyFailure(),
        List.of(
            "TreeMap keeps keys sorted and provides floor, ceiling, and range navigation",
            "TreeMap operations are logarithmic because it uses a balanced search tree",
            "access-order LinkedHashMap moves reads to the newest end",
            "removeEldestEntry creates bounded least-recently-used eviction"));
  }

  private String nullKeyFailure() {
    try {
      new TreeMap<String, String>().put(null, "value");
      return "no failure";
    } catch (NullPointerException exception) {
      return exception.getClass().getSimpleName();
    }
  }
}
