package com.codivora.education.memoryinspector.service;

import com.codivora.education.memoryinspector.dto.BufferPoolView;
import com.codivora.education.memoryinspector.dto.JvmMemorySnapshot;
import com.codivora.education.memoryinspector.dto.MemoryPoolView;
import com.codivora.education.memoryinspector.dto.MemoryRegionView;
import com.codivora.education.memoryinspector.dto.MemoryUsageView;
import com.codivora.education.memoryinspector.exception.UnknownMemoryRegionException;
import java.lang.management.BufferPoolMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryUsage;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class MemoryInspectorService {
  private final Map<String, MemoryRegionView> regions =
      Map.of(
          "heap",
          new MemoryRegionView(
              "heap",
              "shared JVM memory",
              "objects and arrays",
              "garbage collector",
              "OutOfMemoryError: Java heap space"),
          "metaspace",
          new MemoryRegionView(
              "metaspace",
              "native memory",
              "class metadata",
              "class unloading",
              "OutOfMemoryError: Metaspace"),
          "code-cache",
          new MemoryRegionView(
              "code-cache",
              "native memory",
              "JIT-compiled machine code",
              "JIT compiler",
              "CodeCache is full and compilation can be disabled"),
          "stack",
          new MemoryRegionView(
              "stack",
              "one stack per thread",
              "frames, local variables, and references",
              "method return and thread termination",
              "StackOverflowError"),
          "direct-buffer",
          new MemoryRegionView(
              "direct-buffer",
              "native off-heap memory",
              "NIO direct byte buffers",
              "Cleaner after buffer becomes unreachable",
              "OutOfMemoryError: Direct buffer memory"));

  public JvmMemorySnapshot snapshot() {
    var memory = ManagementFactory.getMemoryMXBean();
    var classLoading = ManagementFactory.getClassLoadingMXBean();
    var threads = ManagementFactory.getThreadMXBean();
    List<MemoryPoolView> pools =
        ManagementFactory.getMemoryPoolMXBeans().stream()
            .map(
                pool ->
                    new MemoryPoolView(
                        pool.getName(), pool.getType().name(), toView(pool.getUsage())))
            .sorted(Comparator.comparing(MemoryPoolView::name))
            .toList();
    List<BufferPoolView> buffers =
        ManagementFactory.getPlatformMXBeans(BufferPoolMXBean.class).stream()
            .map(
                pool ->
                    new BufferPoolView(
                        pool.getName(),
                        pool.getCount(),
                        pool.getMemoryUsed(),
                        pool.getTotalCapacity()))
            .sorted(Comparator.comparing(BufferPoolView::name))
            .toList();
    return new JvmMemorySnapshot(
        Instant.now(),
        toView(memory.getHeapMemoryUsage()),
        toView(memory.getNonHeapMemoryUsage()),
        pools,
        buffers,
        classLoading.getLoadedClassCount(),
        classLoading.getTotalLoadedClassCount(),
        classLoading.getUnloadedClassCount(),
        threads.getThreadCount(),
        threads.getPeakThreadCount(),
        Runtime.getRuntime().availableProcessors());
  }

  public List<MemoryRegionView> regions() {
    return regions.values().stream().sorted(Comparator.comparing(MemoryRegionView::name)).toList();
  }

  public MemoryRegionView region(String requestedName) {
    String normalized =
        requestedName.trim().toLowerCase(Locale.ROOT).replace('_', '-').replace(' ', '-');
    MemoryRegionView region = regions.get(normalized);
    if (region == null) {
      throw new UnknownMemoryRegionException(requestedName);
    }
    return region;
  }

  private MemoryUsageView toView(MemoryUsage usage) {
    return new MemoryUsageView(
        usage.getInit(), usage.getUsed(), usage.getCommitted(), usage.getMax());
  }
}
