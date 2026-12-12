package com.codivora.education.iterationsafety.dto;

import java.util.List;

public record IterationView(
    String mode,
    List<String> initialValues,
    List<String> finalValues,
    boolean traversalCompleted,
    String failure,
    String mechanism,
    List<String> rules) {}
