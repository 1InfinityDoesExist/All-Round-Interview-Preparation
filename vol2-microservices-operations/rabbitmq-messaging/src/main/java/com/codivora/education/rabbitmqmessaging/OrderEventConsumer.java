package com.codivora.education.rabbitmqmessaging;

import com.rabbitmq.client.Channel;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

  private static final Logger log = LoggerFactory.getLogger(OrderEventConsumer.class);

  @RabbitListener(queues = RabbitConfig.QUEUE)
  public void receive(
      OrderCreatedEvent event, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long tag)
      throws IOException {
    try {
      log.info("Received: {}", event);
      processOrder(event);
      channel.basicAck(tag, false); // manual ack only after success
    } catch (Exception ex) {
      channel.basicNack(tag, false, false); // reject, send to DLQ, don't requeue infinitely
    }
  }

  private void processOrder(OrderCreatedEvent event) {
    // business logic would go here
  }
}
