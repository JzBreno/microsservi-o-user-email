package dev.java10x.email.dto;

import java.util.UUID;

public record EmailDTO(
        UUID userId,      // Mudado de 'id' para 'userId' para bater com o UserProducer
        String emailTo,   // Adicionado: o ms-user envia este campo
        String emailSubject, // Adicionado: o ms-user envia este campo
        String body       // Mantido
) {
}