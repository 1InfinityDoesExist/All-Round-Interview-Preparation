package com.codivora.education.tracingcaller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class TracingCallerApplication {
  public static void main(String[] args) {
    SpringApplication.run(TracingCallerApplication.class, args);
  }

  /**
   * A plain (non-load-balanced) RestTemplate. Micrometer Tracing's
   * ObservationRestTemplateCustomizer auto-instruments this bean once it's on the classpath, so
   * trace/span headers are injected on every outgoing call with no manual propagation code needed.
   */
  @Bean
  public RestTemplate restTemplate(RestTemplateBuilder builder) {
    return builder.build();
  }
}
