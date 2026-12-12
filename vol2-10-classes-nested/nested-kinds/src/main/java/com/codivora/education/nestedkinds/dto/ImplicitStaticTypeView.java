package com.codivora.education.nestedkinds.dto;

public record ImplicitStaticTypeView(
    String type, boolean interfaceType, boolean enumType, boolean staticMember, String rule) {}
