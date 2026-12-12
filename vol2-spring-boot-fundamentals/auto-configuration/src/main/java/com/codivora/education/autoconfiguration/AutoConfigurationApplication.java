package com.codivora.education.autoconfiguration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AutoConfigurationApplication {
  public static void main(String[] args) {
    SpringApplication.run(AutoConfigurationApplication.class, args);
  }
}
