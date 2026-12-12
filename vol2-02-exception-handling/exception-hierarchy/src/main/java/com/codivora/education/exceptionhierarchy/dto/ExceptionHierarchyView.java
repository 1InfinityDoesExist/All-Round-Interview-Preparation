package com.codivora.education.exceptionhierarchy.dto;

import java.util.List;

public record ExceptionHierarchyView(
    String mode,
    String outcome,
    String exceptionType,
    boolean compilerEnforced,
    String callerAction,
    List<String> rules) {}
