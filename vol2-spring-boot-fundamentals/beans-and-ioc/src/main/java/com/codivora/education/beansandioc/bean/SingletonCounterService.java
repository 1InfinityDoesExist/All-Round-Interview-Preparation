package com.codivora.education.beansandioc.bean;

/**
 * Registered with the default (singleton) scope: the container creates exactly one instance for the
 * whole ApplicationContext and hands out the same reference to every caller.
 */
public class SingletonCounterService {
  private final String instanceId = Integer.toHexString(System.identityHashCode(this));

  public String getInstanceId() {
    return instanceId;
  }
}
