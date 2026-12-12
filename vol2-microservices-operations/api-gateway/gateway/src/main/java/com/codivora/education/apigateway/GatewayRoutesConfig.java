package com.codivora.education.apigateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

  /**
   * No Eureka in this self-contained module, so the route points at an explicit backend URI instead
   * of the usual lb://SERVICE-NAME.
   */
  @Bean
  public RouteLocator routes(RouteLocatorBuilder builder) {
    return builder
        .routes()
        .route(
            "gateway-backend-service",
            r ->
                r.path("/api/users/**").filters(f -> f.stripPrefix(0)).uri("http://localhost:9972"))
        .build();
  }
}
