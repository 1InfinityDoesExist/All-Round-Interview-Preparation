package com.codivora.education.checkedstreams.dto;

import java.util.List;

public record CheckedStreamsView(
    String mode,
    String outcome,
    List<String> files,
    List<String> contents,
    String wrapperType,
    String causeType,
    String causeMessage,
    List<String> notes) {}
