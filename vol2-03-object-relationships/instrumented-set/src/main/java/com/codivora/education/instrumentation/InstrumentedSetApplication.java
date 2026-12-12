package com.codivora.education.instrumentation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InstrumentedSetApplication {
  public static void main(String[] args) {
    SpringApplication.run(InstrumentedSetApplication.class, args);
  }
}
