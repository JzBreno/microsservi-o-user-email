package dev.java10x.producer;

import dev.java10x.domain.UserModel;
import dev.java10x.dto.EmailDto;
import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserProducer {

    final RabbitTemplate rabbitTemplate;
    private final Logger log = LoggerFactory.getLogger(UserProducer.class);
    @Value("${EMAIL_QUEUE}")
    private String routingKey;

    public UserProducer(RabbitTemplate rabbitTemplate) {
        log.info("Iniciando UserProducer");
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishEvent(UserModel userModel) {
        log.info("Iniciando UserProducer");
        var emailDto = new EmailDto();
        emailDto.setUserId(userModel.getUserId());
        emailDto.setEmailTo(userModel.getEmail());
        emailDto.setEmailSubject("Welcome to Java10x");
        emailDto.setBody("Hello " + userModel.getName() + ",\n\nWelcome to Java10x! We are excited to have you on board.\n\nBest regards,\nJava10x Team");

        log.info("Sending email to user: " + emailDto.getEmailTo());
        log.info("Sending email to user: " + emailDto.getEmailSubject());

        rabbitTemplate.convertAndSend("", routingKey, emailDto);
        log.info("Mensagem enviada para a fila: " + routingKey);
    }

}
