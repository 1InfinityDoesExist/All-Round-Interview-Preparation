package com.codivora.education.bluegreendeployment.service;

/**
 * The single interface both environments implement. In a real blue-green setup, Blue and Green are
 * two entire separately-deployed processes behind a load-balancer Service; here they're two beans
 * in one process, standing in for "two fully independent environments running the same interface,"
 * which is the part of the pattern this module demonstrates.
 */
public interface VersionedService {

  VersionedResponse handle(String requestId);
}
