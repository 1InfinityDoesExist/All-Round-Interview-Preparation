package com.codivora.education.kafkamessaging;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaTopicConfig {

  @Bean
  public NewTopic ordersTopic() {
    // replicas=1 assumes a single local broker (see README for the docker run
    // command); bump this in a real multi-broker cluster.
    return TopicBuilder.name("orders").partitions(3).replicas(1).build();
  }

  @Bean
  public DefaultErrorHandler errorHandler(KafkaTemplate<String, Object> template) {
    var recoverer = new DeadLetterPublishingRecoverer(template);
    return new DefaultErrorHandler(recoverer, new FixedBackOff(1000L, 3)); // 3 retries, 1s apart
  }
}
