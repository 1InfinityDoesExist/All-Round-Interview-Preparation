package com.codivora.education.sealedshapes.dto;

import java.util.List;

public record ShapeAreaView(
    String concreteType,
    double area,
    List<String> permittedSubtypes,
    String dispatch,
    String rejectedExtension) {}
