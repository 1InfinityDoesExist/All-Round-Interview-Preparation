package com.codivora.education.threadlocal.service;

import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.springframework.stereotype.Service;

@Service
public class ThreadLocalCleanupService {
  public Map<String, Object> demonstrate() throws ExecutionException, InterruptedException {
    ExecutorService executor = Executors.newSingleThreadExecutor();
    ThreadLocal<String> context = new ThreadLocal<>();
    try {
      executor.submit(() -> context.set("request-one")).get();
      String leakedValue = executor.submit(context::get).get();

      executor
          .submit(
              () -> {
                try {
                  context.set("request-two");
                } finally {
                  context.remove();
                }
              })
          .get();
      String valueAfterCleanup = executor.submit(context::get).get();

      return Map.of(
          "missingCleanup",
          Map.of("nextTaskObserved", leakedValue, "leaked", leakedValue != null),
          "finallyCleanup",
          Map.of("nextTaskObservedNull", valueAfterCleanup == null, "leaked", false));
    } finally {
      executor.shutdownNow();
    }
  }
}
