package com.codivora.education.sagapattern.dto;

import java.util.List;

public record SagaResult(String sagaId, String finalState, List<String> log) {}
