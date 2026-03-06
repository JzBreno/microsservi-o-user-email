package dev.java10x.email.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    Logger log = LoggerFactory.getLogger(EmailConsumer.class);

    @RabbitListener(queues = "email-queue")
    public void listenEmailQueue(@Payload String string) {
        log.info("Listening Email Queue: " + string);
    }



}
