package com.codivora.education.cleanup.service;

import com.codivora.education.cleanup.domain.ManagedResource;
import com.codivora.education.cleanup.dto.CleanupReport;
import com.codivora.education.cleanup.exception.ResourceClosedException;
import org.springframework.stereotype.Service;

@Service
public class ResourceCleanupService {
  public CleanupReport tryWithResources() {
    ManagedResource resource = new ManagedResource("file-channel");
    String before;
    try (resource) {
      before = resource.use();
    }
    return report(
        "try-with-resources",
        before,
        resource,
        "close runs at the end of the try block even when work throws");
  }

  public CleanupReport cleanerSafetyNet() {
    ManagedResource resource = new ManagedResource("native-handle");
    String before = resource.use();
    resource.runRegisteredCleanup();
    return report(
        "cleaner-safety-net",
        before,
        resource,
        "the registered action is invoked explicitly because GC timing is not guaranteed");
  }

  public void useAfterCloseFailure() {
    ManagedResource resource = new ManagedResource("closed-resource");
    resource.close();
    resource.use();
  }

  private CleanupReport report(
      String scenario, String before, ManagedResource resource, String guarantee) {
    String after;
    try {
      resource.use();
      after = "unexpectedly usable";
    } catch (ResourceClosedException exception) {
      after = exception.getMessage();
    }
    return new CleanupReport(
        scenario, before, resource.isClosed(), resource.cleanupExecutions(), after, guarantee);
  }
}
