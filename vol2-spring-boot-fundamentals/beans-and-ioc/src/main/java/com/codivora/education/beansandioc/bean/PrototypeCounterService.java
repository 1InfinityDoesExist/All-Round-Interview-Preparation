package com.codivora.education.beansandioc.bean;

/**
 * Registered with prototype scope: the container builds a brand-new instance every time one is
 * requested. Never hand-wire this directly into a singleton's field/constructor -- that resolves it
 * once at startup and defeats the point of the scope (see the "prototype in a singleton" trap).
 * Callers must ask an ObjectProvider for a fresh instance on every use.
 */
public class PrototypeCounterService {
  private final String instanceId = Integer.toHexString(System.identityHashCode(this));

  public String getInstanceId() {
    return instanceId;
  }
}
