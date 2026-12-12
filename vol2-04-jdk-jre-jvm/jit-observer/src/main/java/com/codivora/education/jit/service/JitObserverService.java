package com.codivora.education.jit.service;

import com.codivora.education.jit.dto.JitRunResponse;
import java.lang.management.CompilationMXBean;
import java.lang.management.ManagementFactory;
import org.springframework.stereotype.Service;

@Service
public class JitObserverService {
  private volatile long checksum;

  public JitRunResponse run(long iterations) {
    if (iterations < 1 || iterations > 100_000_000) {
      throw new IllegalArgumentException("iterations must be between 1 and 100000000");
    }
    CompilationMXBean compiler = ManagementFactory.getCompilationMXBean();
    boolean monitoringSupported =
        compiler != null && compiler.isCompilationTimeMonitoringSupported();
    long compilationBefore = monitoringSupported ? compiler.getTotalCompilationTime() : -1;
    long started = System.nanoTime();
    long localChecksum = 0;
    for (long index = 0; index < iterations; index++) {
      localChecksum += hotCalculation(index);
    }
    checksum = localChecksum;
    long elapsed = System.nanoTime() - started;
    long compilationAfter = monitoringSupported ? compiler.getTotalCompilationTime() : -1;
    return new JitRunResponse(
        compiler == null ? "unavailable" : compiler.getName(),
        monitoringSupported,
        iterations,
        elapsed,
        compilationBefore,
        compilationAfter,
        checksum,
        "Total compilation time is JVM-wide; repeat the request to observe warm-up effects");
  }

  private long hotCalculation(long value) {
    return (value * 31 + 17) ^ (value >>> 3);
  }
}
