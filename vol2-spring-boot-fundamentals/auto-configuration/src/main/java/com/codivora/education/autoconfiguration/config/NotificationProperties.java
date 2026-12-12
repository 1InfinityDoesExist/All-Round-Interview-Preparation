package com.codivora.education.autoconfiguration.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// Discovered by @ConfigurationPropertiesScan on the main application class (no @Component
// needed). Binds every "app.notification.*" key from application.properties -- relaxed
// binding means "from-address" in properties/YAML maps onto the fromAddress field below.
//
// NOTE: this module intentionally does not depend on spring-boot-starter-validation (that
// starter is reserved for the rest-crud-api module), so this class is a plain, unvalidated
// @ConfigurationProperties bean rather than adding @Validated/@NotBlank/@Min here.
@ConfigurationProperties(prefix = "app.notification")
public class NotificationProperties {

  private String fromAddress = "noreply@example.com";

  private int retryAttempts = 3;

  public String getFromAddress() {
    return fromAddress;
  }

  public void setFromAddress(String fromAddress) {
    this.fromAddress = fromAddress;
  }

  public int getRetryAttempts() {
    return retryAttempts;
  }

  public void setRetryAttempts(int retryAttempts) {
    this.retryAttempts = retryAttempts;
  }
}
