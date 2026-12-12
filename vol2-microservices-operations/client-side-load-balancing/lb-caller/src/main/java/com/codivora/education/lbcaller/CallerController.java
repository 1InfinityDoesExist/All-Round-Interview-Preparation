package com.codivora.education.lbcaller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CallerController {

  private final RestTemplate restTemplate;

  public CallerController(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  /**
   * "backend-service" is a logical name -- Spring Cloud LoadBalancer resolves it to one of the two
   * hardcoded instances (port 9967 or 9968), round-robin.
   */
  @GetMapping("/call-backend")
  public String callBackend() {
    return restTemplate.getForObject("http://backend-service/backend-info", String.class);
  }
}
