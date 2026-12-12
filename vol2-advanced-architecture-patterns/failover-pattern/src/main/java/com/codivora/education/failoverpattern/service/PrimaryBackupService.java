package com.codivora.education.failoverpattern.service;

/**
 * The one interface the rest of the application (specifically {@link
 * com.codivora.education.failoverpattern.router.FailoverRouter}) depends on. It doesn't matter to a
 * caller whether the instance behind it is the primary or the secondary — that's exactly the point
 * of the pattern: the standby is a drop-in replacement for the active instance.
 */
public interface PrimaryBackupService {

  ServiceReply handle(String requestId);
}
