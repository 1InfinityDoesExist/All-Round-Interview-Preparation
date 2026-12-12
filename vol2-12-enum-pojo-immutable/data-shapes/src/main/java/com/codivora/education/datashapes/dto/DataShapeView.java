package com.codivora.education.datashapes.dto;

import java.util.List;

public record DataShapeView(
    String kind,
    String className,
    boolean record,
    boolean serializable,
    boolean publicNoArgumentConstructor,
    List<String> declaredMethods,
    boolean mutable,
    boolean equalContentHasValueEquality,
    String convention) {}
