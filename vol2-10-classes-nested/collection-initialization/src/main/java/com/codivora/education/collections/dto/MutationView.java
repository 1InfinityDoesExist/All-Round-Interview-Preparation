package com.codivora.education.collections.dto;

import java.util.Map;

public record MutationView(
    String style, boolean mutationSucceeded, String result, Map<String, String> entries) {}
