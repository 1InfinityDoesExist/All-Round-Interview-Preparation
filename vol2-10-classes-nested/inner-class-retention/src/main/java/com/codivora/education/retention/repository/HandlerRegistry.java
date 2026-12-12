package com.codivora.education.retention.repository;

import com.codivora.education.retention.entity.RegisteredHandler;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class HandlerRegistry {
  private final ConcurrentMap<String, RegisteredHandler> handlers = new ConcurrentHashMap<>();

  public RegisteredHandler save(RegisteredHandler handler) {
    handlers.put(handler.screenId(), handler);
    return handler;
  }

  public Optional<RegisteredHandler> delete(String screenId) {
    return Optional.ofNullable(handlers.remove(screenId));
  }

  public List<RegisteredHandler> findAll() {
    return List.copyOf(handlers.values());
  }
}
