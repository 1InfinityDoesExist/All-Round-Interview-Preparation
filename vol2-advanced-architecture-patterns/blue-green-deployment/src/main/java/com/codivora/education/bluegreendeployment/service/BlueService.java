package com.codivora.education.bluegreendeployment.service;

import org.springframework.stereotype.Component;

/** The currently-live environment at application startup: version 1.0. */
@Component("blueService")
public class BlueService implements VersionedService {

  @Override
  public VersionedResponse handle(String requestId) {
    return new VersionedResponse(
        "1.0", "blue", requestId, "response from the Blue environment (version 1.0)");
  }
}
