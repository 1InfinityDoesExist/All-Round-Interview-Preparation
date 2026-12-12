package com.codivora.education.initorder.service;

import com.codivora.education.initorder.domain.ChildObject;
import com.codivora.education.initorder.domain.TraceLog;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class InitializationOrderService {
  public Map<String, Object> create() {
    int before = TraceLog.snapshot().size();
    new ChildObject();
    int afterFirst = TraceLog.snapshot().size();
    new ChildObject();
    return Map.of(
        "events",
        TraceLog.snapshot(),
        "eventsBeforeRequest",
        before,
        "eventsAddedByFirstObject",
        afterFirst - before,
        "eventsAddedBySecondObject",
        TraceLog.snapshot().size() - afterFirst);
  }
}
