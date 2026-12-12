package com.codivora.education.failoverpattern.service;

import org.springframework.stereotype.Component;

/**
 * The standby. Always available — in a real system this would be backed by its own (continuously
 * replicated) data store in a different region; here it's simply a bean that never simulates
 * failure, so the router always has somewhere safe to fall through to.
 */
@Component("secondaryService")
public class SecondaryService implements PrimaryBackupService {

  @Override
  public ServiceReply handle(String requestId) {
    return new ServiceReply("secondary", requestId, "handled by the secondary (standby) instance");
  }
}
