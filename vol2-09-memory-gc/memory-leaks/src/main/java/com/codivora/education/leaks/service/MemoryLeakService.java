package com.codivora.education.leaks.service;

import com.codivora.education.leaks.dto.LeakStatus;
import com.codivora.education.leaks.dto.PublishResult;
import com.codivora.education.leaks.dto.RetentionResult;
import com.codivora.education.leaks.entity.CachedPayload;
import com.codivora.education.leaks.entity.EventSubscriber;
import com.codivora.education.leaks.exception.InvalidRetentionRequestException;
import com.codivora.education.leaks.exception.RetentionNotFoundException;
import com.codivora.education.leaks.repository.InMemoryPayloadRepository;
import com.codivora.education.leaks.repository.InMemorySubscriberRepository;
import java.time.Instant;
import org.springframework.stereotype.Service;

@Service
public class MemoryLeakService {
  private static final int MAX_KILOBYTES = 256;

  private final InMemoryPayloadRepository payloadRepository;
  private final InMemorySubscriberRepository subscriberRepository;

  public MemoryLeakService(
      InMemoryPayloadRepository payloadRepository,
      InMemorySubscriberRepository subscriberRepository) {
    this.payloadRepository = payloadRepository;
    this.subscriberRepository = subscriberRepository;
  }

  public RetentionResult retainPayload(String key, int kilobytes) {
    validateName(key, "cache key");
    if (kilobytes < 1 || kilobytes > MAX_KILOBYTES) {
      throw new InvalidRetentionRequestException(
          "kilobytes must be between 1 and " + MAX_KILOBYTES);
    }
    CachedPayload payload =
        new CachedPayload(key, new byte[Math.multiplyExact(kilobytes, 1024)], Instant.now());
    payloadRepository.save(payload);
    return cacheResult(key, "retained by static map");
  }

  public RetentionResult releasePayload(String key) {
    payloadRepository
        .delete(key)
        .orElseThrow(() -> new RetentionNotFoundException("cache entry", key));
    return cacheResult(key, "removed from static map");
  }

  public RetentionResult retainListener(String name) {
    validateName(name, "listener name");
    subscriberRepository.save(new EventSubscriber(name));
    return listenerResult(name, "registered with publisher");
  }

  public RetentionResult releaseListener(String name) {
    subscriberRepository
        .delete(name)
        .orElseThrow(() -> new RetentionNotFoundException("listener", name));
    return listenerResult(name, "unregistered from publisher");
  }

  public PublishResult publish(String event) {
    validateName(event, "event");
    return new PublishResult(event, subscriberRepository.publish(event));
  }

  public LeakStatus status() {
    return new LeakStatus(
        payloadRepository.count(),
        payloadRepository.retainedBytes(),
        subscriberRepository.count(),
        "a reachable static collection or publisher keeps its members alive",
        "remove cache entries and unregister listeners when ownership ends");
  }

  private RetentionResult cacheResult(String key, String action) {
    return new RetentionResult(
        "static collection",
        key,
        action,
        payloadRepository.count(),
        payloadRepository.retainedBytes(),
        "the static repository is a GC-root path");
  }

  private RetentionResult listenerResult(String name, String action) {
    return new RetentionResult(
        "listener registration",
        name,
        action,
        subscriberRepository.count(),
        payloadRepository.retainedBytes(),
        "the publisher holds every registered subscriber strongly");
  }

  private void validateName(String value, String field) {
    if (value == null || value.isBlank()) {
      throw new InvalidRetentionRequestException(field + " must not be blank");
    }
  }
}
