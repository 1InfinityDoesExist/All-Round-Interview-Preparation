package com.codivora.education.access.extension;

import com.codivora.education.access.library.BaseComponent;

public final class DerivedComponent extends BaseComponent {
  public String invokeProtectedOnThis() {
    return protectedOperation();
  }

  public String invokeProtectedOnDerived(DerivedComponent other) {
    return other.protectedOperation();
  }
}
