package com.codivora.education.runtime.service;

import com.codivora.education.runtime.RuntimeInspectorApplication;
import com.codivora.education.runtime.dto.RuntimeResponse;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryPoolMXBean;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class RuntimeInspectorService {
  public RuntimeResponse inspect() {
    Runtime runtime = Runtime.getRuntime();
    ClassLoader applicationLoader = RuntimeInspectorApplication.class.getClassLoader();
    ClassLoader platformLoader = ClassLoader.getPlatformClassLoader();
    return new RuntimeResponse(
        Map.of(
            "javaVersion", System.getProperty("java.version"),
            "javaVendor", System.getProperty("java.vendor"),
            "vmName", System.getProperty("java.vm.name"),
            "vmVersion", System.getProperty("java.vm.version"),
            "operatingSystem", System.getProperty("os.name"),
            "architecture", System.getProperty("os.arch")),
        Map.of(
            "application", applicationLoader.getName(),
            "platform", platformLoader.getName(),
            "bootstrap", "represented by null"),
        Map.of(
            "usedBytes", runtime.totalMemory() - runtime.freeMemory(),
            "committedBytes", runtime.totalMemory(),
            "maximumBytes", runtime.maxMemory()),
        ManagementFactory.getMemoryPoolMXBeans().stream()
            .map(MemoryPoolMXBean::getName)
            .sorted()
            .toList());
  }
}
