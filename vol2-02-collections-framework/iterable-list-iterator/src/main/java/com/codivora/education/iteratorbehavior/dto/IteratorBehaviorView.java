package com.codivora.education.iteratorbehavior.dto;

import java.util.List;

public record IteratorBehaviorView(
    List<String> enhancedForTraversal,
    List<String> afterListIteratorEdits,
    List<String> backwardTraversal,
    int nextIndexAfterEdit,
    int previousIndexAfterEdit,
    List<String> rules) {}
