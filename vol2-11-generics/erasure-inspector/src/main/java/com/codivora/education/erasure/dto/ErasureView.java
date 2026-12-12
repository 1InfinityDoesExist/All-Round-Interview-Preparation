package com.codivora.education.erasure.dto;

import java.util.List;

public record ErasureView(
    boolean parameterizationsShareRuntimeClass,
    String runtimeClass,
    List<String> declaredTypeParameters,
    String erasedFieldType,
    String genericFieldSignature,
    List<String> nonReifiableSourceForms,
    String insertedRuntimeCheck) {}
