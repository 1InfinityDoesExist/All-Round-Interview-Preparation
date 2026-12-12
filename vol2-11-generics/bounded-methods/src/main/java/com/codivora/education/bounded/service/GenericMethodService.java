package com.codivora.education.bounded.service;

import com.codivora.education.bounded.dto.GenericMethodRequest;
import com.codivora.education.bounded.dto.GenericMethodView;
import com.codivora.education.bounded.exception.InvalidGenericMethodRequestException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GenericMethodService {
  public GenericMethodView demonstrate(GenericMethodRequest request) {
    validate(request);
    String firstName = firstOrNull(request.names());
    Integer maximumScore = maxOrNull(request.scores());
    return new GenericMethodView(
        firstName,
        maximumScore,
        firstName == null
            ? "String inferred from List<String>"
            : firstName.getClass().getSimpleName(),
        "T extends Comparable<T> unlocks compareTo on values of their own type",
        "firstOrNull and maxOrNull return null for an empty list");
  }

  private static <T> T firstOrNull(List<T> values) {
    return values.isEmpty() ? null : values.getFirst();
  }

  private static <T extends Comparable<T>> T maxOrNull(List<T> values) {
    if (values.isEmpty()) {
      return null;
    }
    T best = values.getFirst();
    for (T value : values) {
      if (value.compareTo(best) > 0) {
        best = value;
      }
    }
    return best;
  }

  private void validate(GenericMethodRequest request) {
    if (request == null || request.names() == null || request.scores() == null) {
      throw new InvalidGenericMethodRequestException("names and scores are required");
    }
    if (request.names().stream().anyMatch(value -> value == null)
        || request.scores().stream().anyMatch(value -> value == null)) {
      throw new InvalidGenericMethodRequestException("lists must not contain null elements");
    }
  }
}
