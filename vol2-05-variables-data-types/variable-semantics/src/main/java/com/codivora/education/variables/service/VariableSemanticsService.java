package com.codivora.education.variables.service;

import com.codivora.education.variables.domain.MutableBox;
import com.codivora.education.variables.domain.ShadowedValue;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class VariableSemanticsService {
  public Map<String, Object> demonstrate() {
    int primitiveOriginal = 10;
    int primitiveCopy = primitiveOriginal;
    primitiveCopy = 99;

    MutableBox referencedOriginal = new MutableBox(10);
    MutableBox referenceCopy = referencedOriginal;
    referenceCopy.setValue(99);

    byte compound = 100;
    compound += 50;

    ShadowedValue shadowed = new ShadowedValue();
    int incorrectResult = shadowed.incorrectSet(7);
    int correctResult = shadowed.correctSet(7);

    return Map.of(
        "primitiveCopy",
        Map.of("original", primitiveOriginal, "copy", primitiveCopy, "independent", true),
        "referenceCopy",
        Map.of(
            "originalValue", referencedOriginal.getValue(),
            "copyValue", referenceCopy.getValue(),
            "sameObject", referencedOriginal == referenceCopy),
        "compoundAssignment",
        Map.of("source", 100, "added", 50, "byteResult", compound, "hiddenNarrowingCast", true),
        "shadowing",
        Map.of("withoutThis", incorrectResult, "withThis", correctResult));
  }
}
