package com.codivora.education.backendb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class BackendBApplication {
  public static void main(String[] args) {
    SpringApplication.run(BackendBApplication.class, args);
  }
}

@RestController
class BackendInfoController {
  @GetMapping("/backend-info")
  public String backendInfo() {
    return "Response from backend instance on port 9968";
  }
}
