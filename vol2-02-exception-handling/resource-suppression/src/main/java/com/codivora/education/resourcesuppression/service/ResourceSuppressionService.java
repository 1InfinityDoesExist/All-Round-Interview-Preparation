package com.codivora.education.resourcesuppression.service;

import com.codivora.education.resourcesuppression.dto.ResourceSuppressionView;
import com.codivora.education.resourcesuppression.entity.TrackedResource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ResourceSuppressionService {
  public ResourceSuppressionView demonstrate(String mode) {
    if (!List.of("success", "failure").contains(mode)) {
      throw new IllegalArgumentException("mode must be success or failure");
    }
    List<String> events = new ArrayList<>();
    String primary = "none";
    List<String> suppressed = List.of();
    boolean failure = "failure".equals(mode);
    try (TrackedResource first = new TrackedResource("first", failure, events);
        TrackedResource second = new TrackedResource("second", failure, events)) {
      events.add("body");
      if (failure) {
        throw new IllegalArgumentException("body failed");
      }
    } catch (RuntimeException exception) {
      primary = exception.getMessage();
      suppressed = Arrays.stream(exception.getSuppressed()).map(Throwable::getMessage).toList();
    }
    return new ResourceSuppressionView(
        mode,
        List.copyOf(events),
        primary,
        suppressed,
        closesInReverse(events),
        List.of(
            "try-with-resources closes every AutoCloseable on normal and exceptional exits",
            "resources close in reverse declaration order",
            "a body failure remains primary while close failures are suppressed"));
  }

  private boolean closesInReverse(List<String> events) {
    return events.indexOf("close:second") < events.indexOf("close:first");
  }
}
