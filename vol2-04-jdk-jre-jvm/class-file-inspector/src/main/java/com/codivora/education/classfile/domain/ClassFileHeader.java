package com.codivora.education.classfile.domain;

public record ClassFileHeader(String magic, int minorVersion, int majorVersion, int javaRelease) {}
