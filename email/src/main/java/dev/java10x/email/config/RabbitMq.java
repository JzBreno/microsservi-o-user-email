package dev.java10x.email.config;

import org.springframework.amqp.core.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMq {

    private final String queueName =  "email-queue";
    private final Logger log = LoggerFactory.getLogger(RabbitMq.class);

    @Bean
    public Queue queue() {
        log.info("Creating email queue");
        return new Queue(queueName, true);
    }

}
