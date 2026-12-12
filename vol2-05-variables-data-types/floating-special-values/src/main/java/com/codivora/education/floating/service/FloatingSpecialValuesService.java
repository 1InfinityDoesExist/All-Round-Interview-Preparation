package com.codivora.education.floating.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class FloatingSpecialValuesService {
  public Map<String, Object> demonstrate() {
    double nan = Double.NaN;
    double positiveZero = 0.0;
    double negativeZero = -0.0;
    return Map.of(
        "nanScenario",
        Map.of(
            "primitiveEquality", nan == nan,
            "wrapperEquality", Double.valueOf(nan).equals(Double.NaN),
            "recommendedCheck", Double.isNaN(nan)),
        "signedZeroScenario",
        Map.of(
            "primitiveEquality", positiveZero == negativeZero,
            "wrapperEquality", Double.valueOf(positiveZero).equals(negativeZero),
            "compareResult", Double.compare(positiveZero, negativeZero)));
  }
}
