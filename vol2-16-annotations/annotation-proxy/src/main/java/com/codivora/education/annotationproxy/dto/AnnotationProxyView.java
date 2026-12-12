package com.codivora.education.annotationproxy.dto;

import java.util.List;

public record AnnotationProxyView(
    boolean annotationTypeIsInterface,
    boolean extendsAnnotationContract,
    boolean runtimeObjectIsProxy,
    String runtimeImplementation,
    String name,
    int retries,
    String handler,
    String mode,
    List<String> tags,
    List<String> elementMethods,
    List<String> legalElementKinds,
    List<String> rejectedDeclarations) {}
