package com.codivora.education.autoconfiguration.config;

import com.codivora.education.autoconfiguration.greeting.EnthusiasticGreetingStyle;
import com.codivora.education.autoconfiguration.greeting.GreetingStyle;
import com.codivora.education.autoconfiguration.greeting.PlainGreetingStyle;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * A hand-written stand-in for the kind of {@code @AutoConfiguration} class Spring Boot's own
 * starters register internally (see book Topic 7): which {@link GreetingStyle} bean ends up in the
 * context depends entirely on what's in application.properties, not on any code change.
 */
@Configuration
public class GreetingAutoConfiguration {

  // Only registered if app.greeting.enthusiastic=true is set. Flip it to false (or remove the
  // property) and this bean's @ConditionalOnProperty check fails, so it never gets created.
  @Bean
  @ConditionalOnProperty(prefix = "app.greeting", name = "enthusiastic", havingValue = "true")
  public GreetingStyle enthusiasticGreetingStyle() {
    return new EnthusiasticGreetingStyle();
  }

  // Backs off automatically if a GreetingStyle bean already exists (i.e. the enthusiastic one
  // above already fired) -- the same @ConditionalOnMissingBean escape-hatch pattern that lets
  // an application always override an auto-configured default with its own bean.
  @Bean
  @ConditionalOnMissingBean(GreetingStyle.class)
  public GreetingStyle defaultGreetingStyle() {
    return new PlainGreetingStyle();
  }
}
