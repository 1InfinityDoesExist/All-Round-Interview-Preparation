package com.codivora.education.structuredlogging.service;

import com.codivora.education.structuredlogging.exception.DuplicateUserException;
import com.codivora.education.structuredlogging.exception.UserNotFoundException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UserLookupService {
  // Manual SLF4J declaration (the Lombok @Slf4j equivalent, without pulling in Lombok as a
  // dependency for a one-line demo module): a private static final Logger, one per class.
  private static final Logger log = LoggerFactory.getLogger(UserLookupService.class);

  private final Map<Long, String> users =
      new ConcurrentHashMap<>(Map.of(1L, "Ada Lovelace", 2L, "Alan Turing"));

  public String findUser(long id) {
    // INFO: high-level "a request happened" event -- always safe to leave enabled in production.
    log.info("Fetching user with id: {}", id);

    String name = users.get(id);
    if (name == null) {
      // WARN: something unexpected but recoverable -- the request fails cleanly, no bug here.
      log.warn("No user found for id: {}", id);
      throw new UserNotFoundException(id);
    }

    // DEBUG: detail only useful while actively developing/troubleshooting -- noisy at scale,
    // normally disabled in production.
    log.debug("User found: {}", name);
    return name;
  }

  public String createUser(long id, String name) {
    try {
      if (users.containsKey(id)) {
        throw new DuplicateUserException(id);
      }
      users.put(id, name);
      log.info("Created user id={} name={}", id, name);
      return name;
    } catch (DuplicateUserException ex) {
      // ERROR: log the full exception (with stack trace) server-side for diagnosis, but let
      // the global exception handler decide what the CLIENT actually sees (never ex.getMessage()
      // verbatim for unexpected failures -- this one is a known business case, so it's fine).
      log.error("Failed to create user with id={}", id, ex);
      throw ex;
    }
  }
}
