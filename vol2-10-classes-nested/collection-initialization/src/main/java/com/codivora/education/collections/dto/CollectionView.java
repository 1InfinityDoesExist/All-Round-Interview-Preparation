package com.codivora.education.collections.dto;

import java.util.List;
import java.util.Map;

public record CollectionView(
    String style,
    String runtimeClass,
    String superclass,
    boolean anonymousClass,
    List<String> syntheticFields,
    boolean capturesFactory,
    boolean mutable,
    Map<String, String> entries) {}
