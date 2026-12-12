package com.codivora.education.annotationsemantics.dto;

import java.util.List;

public record AnnotationSemanticsView(
    String childConfiguration,
    boolean classAnnotationInherited,
    boolean interfaceAnnotationInherited,
    List<String> repeatableSchedules,
    boolean directRepeatableLookupFindsSingleAnnotation,
    boolean repeatableContainerPresent,
    boolean overriddenMethodInheritsAnnotation,
    List<String> rules) {}
