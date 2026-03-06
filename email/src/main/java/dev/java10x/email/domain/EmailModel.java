package dev.java10x.email.domain;

import dev.java10x.email.enums.EmailStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_EMAIL")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailModel implements Serializable {

    private final static Long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String EmailId;
    @Column(name = "user_id", length = 50)
    private String userId;
    @Column(name = "email_from", length = 50)
    private String EmailFrom;
    @Column(name = "email_to", length = 50)
    private String EmailTo;
    @Column(name = "email_subject", length = 50)
    private String EmailSubject;
    @Column(name = "body")
    private String Body;
    private LocalDateTime sendDateEmail;
    @Enumerated(EnumType.STRING)
    private EmailStatus statusEmail;
}
