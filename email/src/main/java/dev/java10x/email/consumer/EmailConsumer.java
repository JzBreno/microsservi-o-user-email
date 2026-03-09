package dev.java10x.email.consumer;

import dev.java10x.email.dto.EmailDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    Logger log = LoggerFactory.getLogger(EmailConsumer.class);

    @RabbitListener(queues = "email-queue")
    public void listenEmailQueue(@Payload EmailDTO emailDto) {
        log.info("Recebido e-mail para o usuário: " + emailDto.userId());
        log.info("Destinatário: " + emailDto.emailTo());
        // Agora você pode converter o DTO para o Model e salvar
    }



}
