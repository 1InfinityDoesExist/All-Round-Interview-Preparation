package com.codivora.education.rabbitmqmessaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

  static final String EXCHANGE = "order.exchange";
  static final String QUEUE = "order.queue";
  static final String ROUTING_KEY = "order.created";

  @Bean
  public DirectExchange orderExchange() {
    return new DirectExchange(EXCHANGE, true, false);
  }

  @Bean
  public Queue orderQueue() {
    return QueueBuilder.durable(QUEUE)
        .withArgument("x-dead-letter-exchange", "order.dlx") // poison messages -> DLQ
        .build();
  }

  @Bean
  public Binding binding(Queue orderQueue, DirectExchange orderExchange) {
    return BindingBuilder.bind(orderQueue).to(orderExchange).with(ROUTING_KEY);
  }

  @Bean
  public MessageConverter jsonMessageConverter() {
    return new Jackson2JsonMessageConverter();
  }
}
