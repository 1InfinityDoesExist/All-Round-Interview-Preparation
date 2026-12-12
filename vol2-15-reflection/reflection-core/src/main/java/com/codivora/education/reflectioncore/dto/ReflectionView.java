package com.codivora.education.reflectioncore.dto;

import java.util.List;

public record ReflectionView(
    String loadedClass,
    boolean classObjectsIdentical,
    List<String> declaredFields,
    List<String> declaredMethods,
    List<String> publicMethods,
    String changedField,
    String invokedResult,
    String accessRule) {}
