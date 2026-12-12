package com.codivora.education.beansandioc.bean;

/**
 * Registered with request scope: one instance per HTTP request. Only valid inside an active web
 * request thread, which is why the bean definition uses a CGLIB scoped proxy (TARGET_CLASS) so it
 * can still be injected into the singleton-scoped controller at startup.
 */
public class RequestCounterService {
  private final String instanceId = Integer.toHexString(System.identityHashCode(this));

  public String getInstanceId() {
    return instanceId;
  }
}
