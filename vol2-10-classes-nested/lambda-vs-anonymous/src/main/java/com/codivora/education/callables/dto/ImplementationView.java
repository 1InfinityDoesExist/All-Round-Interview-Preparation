package com.codivora.education.callables.dto;

import java.util.List;

public record ImplementationView(
    String mechanism,
    String runtimeClass,
    boolean hiddenClass,
    boolean syntheticClass,
    boolean anonymousClass,
    List<String> declaredFields,
    String thisResolvesTo,
    boolean sameInstanceObserved,
    String identityRule) {}
