package com.codivora.education.enumcollections.dto;

import java.util.List;
import java.util.Map;

public record EnumCollectionsView(
    Map<String, List<String>> allowedTransitions,
    List<String> terminalStates,
    boolean createdCanMoveToPaid,
    boolean deliveredCanMoveToPaid,
    List<String> rules) {}
