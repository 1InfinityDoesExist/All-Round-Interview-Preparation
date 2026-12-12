package com.codivora.education.configactuator.info;

import java.time.Instant;
import java.util.Map;
import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

// A custom /actuator/info contributor. Any bean implementing InfoContributor is picked up
// automatically and merged into the /actuator/info response alongside the static "info.*"
// properties from application.properties.
@Component
public class DemoInfoContributor implements InfoContributor {
  private final Instant startedAt = Instant.now();

  @Override
  public void contribute(Info.Builder builder) {
    builder.withDetail(
        "demo",
        Map.of(
            "module", "config-and-actuator",
            "startedAt", startedAt.toString(),
            "note", "This block was added by a custom InfoContributor bean."));
  }
}
