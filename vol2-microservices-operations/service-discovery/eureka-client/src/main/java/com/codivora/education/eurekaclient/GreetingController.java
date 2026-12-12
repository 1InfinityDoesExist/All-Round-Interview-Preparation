package com.codivora.education.eurekaclient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

  @GetMapping("/hello")
  public String hello() {
    return "Hello from eureka-client running on port 9962";
  }
}
