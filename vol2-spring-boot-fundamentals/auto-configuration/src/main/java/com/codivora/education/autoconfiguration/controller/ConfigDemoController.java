package com.codivora.education.autoconfiguration.controller;

import com.codivora.education.autoconfiguration.config.NotificationProperties;
import com.codivora.education.autoconfiguration.dto.ConfigDemoResponse;
import com.codivora.education.autoconfiguration.greeting.GreetingStyle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigDemoController {
  private final GreetingStyle greetingStyle;
  private final NotificationProperties notificationProperties;

  public ConfigDemoController(
      GreetingStyle greetingStyle, NotificationProperties notificationProperties) {
    this.greetingStyle = greetingStyle;
    this.notificationProperties = notificationProperties;
  }

  @GetMapping("/config-demo")
  public ConfigDemoResponse configDemo(@RequestParam(defaultValue = "Reader") String name) {
    return new ConfigDemoResponse(
        greetingStyle.apply(name),
        greetingStyle.describe(),
        notificationProperties.getFromAddress(),
        notificationProperties.getRetryAttempts());
  }
}
