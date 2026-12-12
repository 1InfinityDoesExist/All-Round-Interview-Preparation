package com.codivora.education.memoryinspector.exception;

public class UnknownMemoryRegionException extends RuntimeException {
  public UnknownMemoryRegionException(String region) {
    super("Unknown JVM memory region: " + region);
  }
}
