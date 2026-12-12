package com.codivora.education.sagachoreography.timeline;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Component;

/**
 * In orchestration ({@code saga-pattern}), a single {@code OrderSagaOrchestrator} object builds one
 * {@code List<String> log} as it explicitly calls each step — that log is itself proof there IS a
 * central coordinator. In choreography there is deliberately no such object: four independent
 * listeners each react to events without knowing about one another. This bean exists purely for
 * testability — GET /orders/{id} needs *some* way to show "what happened" — and every listener
 * appends to it independently, from the outside, the same way a support engineer would otherwise
 * have to grep four separate services' logs to reconstruct the same story.
 */
@Component
public class OrderTimeline {

  private final Map<String, List<String>> timelines = new ConcurrentHashMap<>();

  public void append(String orderId, String entry) {
    timelines.computeIfAbsent(orderId, id -> new CopyOnWriteArrayList<>()).add(entry);
  }

  public List<String> get(String orderId) {
    return timelines.getOrDefault(orderId, List.of());
  }
}
