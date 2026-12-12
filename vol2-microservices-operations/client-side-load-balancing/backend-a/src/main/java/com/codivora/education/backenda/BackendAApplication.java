package com.codivora.education.backenda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class BackendAApplication {
  public static void main(String[] args) {
    SpringApplication.run(BackendAApplication.class, args);
  }
}

@RestController
class BackendInfoController {
  @GetMapping("/backend-info")
  public String backendInfo() {
    return "Response from backend instance on port 9967";
  }
}
