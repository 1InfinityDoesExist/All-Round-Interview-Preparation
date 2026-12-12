package com.codivora.education.access.service;

import com.codivora.education.access.extension.DerivedComponent;
import com.codivora.education.access.library.BaseComponent;
import com.codivora.education.access.library.SamePackageCollaborator;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class AccessBoundaryService {
  public Map<String, Object> demonstrate() {
    BaseComponent base = new BaseComponent();
    DerivedComponent derived = new DerivedComponent();
    return Map.of(
        "public",
        base.publicOperation(),
        "packagePrivate",
        new SamePackageCollaborator().invokePackageOperation(base),
        "protectedAcrossPackage",
        Map.of(
            "throughThis", derived.invokeProtectedOnThis(),
            "throughDerivedReference", derived.invokeProtectedOnDerived(new DerivedComponent())),
        "private",
        base.invokePrivateInternally(),
        "compileTimeRejections",
        Map.of(
            "privateFromOtherClass", true,
            "packagePrivateFromOtherPackage", true,
            "protectedThroughPlainBaseReferenceInOtherPackage", true));
  }
}
