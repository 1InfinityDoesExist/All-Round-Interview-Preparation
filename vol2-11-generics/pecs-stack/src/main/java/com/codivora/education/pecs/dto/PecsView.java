package com.codivora.education.pecs.dto;

import java.util.List;

public record PecsView(
    List<Object> destination,
    List<Integer> swappedSource,
    String producerRule,
    String consumerRule,
    String captureRule) {}
