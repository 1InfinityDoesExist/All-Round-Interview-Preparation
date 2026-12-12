package com.codivora.education.concurrentcollections.service;

import com.codivora.education.concurrentcollections.dto.ConcurrentCollectionsView;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class ConcurrentCollectionsService {
  private static final int INCREMENTS = 100;

  public ConcurrentCollectionsView demonstrate() {
    AtomicResult atomicResult = atomicCounter();

    CopyOnWriteArrayList<String> listeners =
        new CopyOnWriteArrayList<>(List.of("audit", "metrics"));
    Iterator<String> snapshotIterator = listeners.iterator();
    listeners.add("alerts");
    List<String> snapshot = new ArrayList<>();
    snapshotIterator.forEachRemaining(snapshot::add);

    ArrayBlockingQueue<String> queue = new ArrayBlockingQueue<>(1);
    boolean firstOffer = queue.offer("first");
    boolean secondOffer = queue.offer("second");

    return new ConcurrentCollectionsView(
        INCREMENTS,
        atomicResult.value(),
        atomicResult.factoryCalls(),
        List.copyOf(snapshot),
        List.copyOf(listeners),
        firstOffer,
        secondOffer,
        queue.remainingCapacity(),
        List.of(
            "computeIfAbsent performs atomic per-key initialization",
            "individual ConcurrentHashMap operations are safe while hand-written multi-step logic"
                + " is not",
            "CopyOnWriteArrayList iterators read the array snapshot captured at creation",
            "a bounded BlockingQueue exposes backpressure when capacity is exhausted"));
  }

  private AtomicResult atomicCounter() {
    Map<String, AtomicInteger> counters = new ConcurrentHashMap<>();
    AtomicInteger factoryCalls = new AtomicInteger();
    CountDownLatch completed = new CountDownLatch(INCREMENTS);
    ExecutorService executor = Executors.newFixedThreadPool(8);
    try {
      for (int index = 0; index < INCREMENTS; index++) {
        executor.submit(
            () -> {
              counters
                  .computeIfAbsent(
                      "api",
                      key -> {
                        factoryCalls.incrementAndGet();
                        return new AtomicInteger();
                      })
                  .incrementAndGet();
              completed.countDown();
            });
      }
      boolean finished = completed.await(Duration.ofSeconds(5).toMillis(), TimeUnit.MILLISECONDS);
      if (!finished) {
        throw new IllegalStateException("concurrent tasks did not finish");
      }
      return new AtomicResult(counters.get("api").get(), factoryCalls.get());
    } catch (InterruptedException exception) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("concurrent demonstration was interrupted", exception);
    } finally {
      executor.shutdownNow();
    }
  }

  private record AtomicResult(int value, int factoryCalls) {}
}
