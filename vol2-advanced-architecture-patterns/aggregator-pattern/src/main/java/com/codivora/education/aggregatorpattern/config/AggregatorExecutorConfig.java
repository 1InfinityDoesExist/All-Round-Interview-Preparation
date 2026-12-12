package com.codivora.education.aggregatorpattern.config;

import java.util.concurrent.Executor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * A dedicated thread pool for fan-out calls, kept separate from the default {@code
 * ForkJoinPool.commonPool()} (which is shared with unrelated JVM-wide work) and from Tomcat's own
 * request-handling pool, so a burst of dashboard requests can't starve — or be starved by —
 * anything else running in this process.
 */
@Configuration
public class AggregatorExecutorConfig {

  @Bean("aggregatorExecutor")
  public Executor aggregatorExecutor() {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(10);
    executor.setMaxPoolSize(20);
    executor.setQueueCapacity(50);
    executor.setThreadNamePrefix("aggregator-");
    executor.initialize();
    return executor;
  }
}
