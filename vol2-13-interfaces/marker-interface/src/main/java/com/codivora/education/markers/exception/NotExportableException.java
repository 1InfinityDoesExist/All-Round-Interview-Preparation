package com.codivora.education.markers.exception;

public class NotExportableException extends RuntimeException {
  public NotExportableException(Class<?> type) {
    super(type.getSimpleName() + " does not implement Exportable");
  }
}
