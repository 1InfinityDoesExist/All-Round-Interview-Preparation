package com.codivora.education.nestedkinds.dto;

import java.util.List;

public record NestedKindsResponse(
    List<NestedKindView> classKinds, List<ImplicitStaticTypeView> implicitlyStaticTypes) {}
