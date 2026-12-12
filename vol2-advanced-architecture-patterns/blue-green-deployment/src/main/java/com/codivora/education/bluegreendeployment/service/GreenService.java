package com.codivora.education.bluegreendeployment.service;

import org.springframework.stereotype.Component;

/**
 * The new environment, fully deployed and running from the moment the app starts, but receiving
 * zero real traffic until {@code TrafficRouter} is switched to it: version 2.0.
 */
@Component("greenService")
public class GreenService implements VersionedService {

  @Override
  public VersionedResponse handle(String requestId) {
    return new VersionedResponse(
        "2.0", "green", requestId, "response from the Green environment (version 2.0)");
  }
}
