package com.codivora.education.multicatchselection.dto;

import java.util.List;

public record CatchSelectionView(
    String mode,
    String outcome,
    String exceptionType,
    String handler,
    String explanation,
    List<String> notes) {}
