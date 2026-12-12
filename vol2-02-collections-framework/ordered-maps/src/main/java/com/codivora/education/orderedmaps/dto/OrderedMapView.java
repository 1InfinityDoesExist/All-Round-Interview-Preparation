package com.codivora.education.orderedmaps.dto;

import java.util.List;
import java.util.Map;

public record OrderedMapView(
    int requestedHour,
    Integer floorHour,
    Integer ceilingHour,
    List<Integer> morningRange,
    Map<String, String> cacheAfterEviction,
    String evictedKey,
    String treeMapNullKeyFailure,
    List<String> rules) {}
