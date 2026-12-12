package com.codivora.education.leaks.repository;

import com.codivora.education.leaks.entity.EventSubscriber;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemorySubscriberRepository {
  private static final ConcurrentMap<String, EventSubscriber> SUBSCRIBERS =
      new ConcurrentHashMap<>();

  public EventSubscriber save(EventSubscriber subscriber) {
    SUBSCRIBERS.put(subscriber.name(), subscriber);
    return subscriber;
  }

  public Optional<EventSubscriber> delete(String name) {
    return Optional.ofNullable(SUBSCRIBERS.remove(name));
  }

  public int count() {
    return SUBSCRIBERS.size();
  }

  public List<String> publish(String event) {
    return SUBSCRIBERS.values().stream()
        .map(subscriber -> subscriber.receive(event))
        .sorted()
        .toList();
  }
}
