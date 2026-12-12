package com.codivora.education.exceptionchaining.dto;

import java.util.List;

public record ExceptionChainView(
    String mode,
    String thrownType,
    String thrownMessage,
    boolean causePreserved,
    String causeType,
    int chainDepth,
    String rootMessage,
    List<String> chain,
    List<String> notes) {}
