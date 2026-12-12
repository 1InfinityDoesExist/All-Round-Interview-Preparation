package com.codivora.education.sealedinterface.dto;

import java.util.List;

public record ShapeView(
    String concreteType, double area, List<String> permittedTypes, String exhaustiveRule) {}
