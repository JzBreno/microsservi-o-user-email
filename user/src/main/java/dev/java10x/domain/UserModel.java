package dev.java10x.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "TB_USERS")
public class UserModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @org.hibernate.annotations.JdbcTypeCode(java.sql.Types.VARCHAR) // Força o uso de String no banco
    @Column(name = "user_id", columnDefinition = "varchar(36)")
    private UUID userId;
    @Column(name = "name", unique = true)
    private String name;
    @Column(name="email")
    private String email;
}
