package com.codivora.education.access.library;

public final class SamePackageCollaborator {
  public String invokePackageOperation(BaseComponent component) {
    return component.packageOperation();
  }
}
