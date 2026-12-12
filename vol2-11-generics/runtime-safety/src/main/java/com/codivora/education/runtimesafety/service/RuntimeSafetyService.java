package com.codivora.education.runtimesafety.service;

import com.codivora.education.runtimesafety.dto.FailureScenario;
import com.codivora.education.runtimesafety.dto.RuntimeSafetyView;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RuntimeSafetyService {
  public RuntimeSafetyView demonstrate() {
    return new RuntimeSafetyView(
        rawTypeFailure(),
        covariantArrayFailure(),
        heapPollutionFailure(),
        "generic checks fail early at compile time; each escape hatch moves failure to runtime");
  }

  @SuppressWarnings({"rawtypes", "unchecked"})
  private FailureScenario rawTypeFailure() {
    try {
      List raw = new ArrayList();
      raw.add("text");
      raw.add(42);
      List<String> strings = raw;
      String value = strings.get(1);
      return unexpected("raw type", value);
    } catch (ClassCastException exception) {
      return failure(
          "raw type",
          exception,
          "unchecked conversion allowed an Integer inside List<String>",
          "declare and populate List<String> without a raw reference");
    }
  }

  private FailureScenario covariantArrayFailure() {
    try {
      Object[] values = new String[1];
      values[0] = 42;
      return unexpected("covariant array", values[0]);
    } catch (ArrayStoreException exception) {
      return failure(
          "covariant array",
          exception,
          "String[] was viewed as Object[] and accepted the write at compile time",
          "use invariant List<String> so the incorrect write cannot compile");
    }
  }

  @SuppressWarnings({"unchecked", "varargs"})
  private FailureScenario heapPollutionFailure() {
    try {
      String value = readAfterPollution(List.of("safe"));
      return unexpected("generic varargs heap pollution", value);
    } catch (ClassCastException exception) {
      return failure(
          "generic varargs heap pollution",
          exception,
          "the reifiable varargs array was overwritten with List<Integer>",
          "do not store into or expose a generic varargs array");
    }
  }

  private static String readAfterPollution(List<String>... lists) {
    Object[] array = lists;
    array[0] = List.of(42);
    return lists[0].getFirst();
  }

  private FailureScenario failure(
      String scenario, RuntimeException exception, String mechanism, String alternative) {
    return new FailureScenario(
        scenario, exception.getClass().getSimpleName(), mechanism, alternative);
  }

  private FailureScenario unexpected(String scenario, Object value) {
    return new FailureScenario(
        scenario,
        "no failure: " + value,
        "the expected invariant was not broken",
        "no alternative needed");
  }
}
