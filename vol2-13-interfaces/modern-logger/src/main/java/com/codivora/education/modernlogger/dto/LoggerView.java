package com.codivora.education.modernlogger.dto;

import java.util.List;

public record LoggerView(
    List<String> capturedLines,
    List<InterfaceMethodView> declaredMethods,
    List<String> publicContractMethods,
    String evolutionRule) {}
