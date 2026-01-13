package com.jco.bankbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "bbanking_password_reset_token")
public class PasswordResetToken implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_password_reset_token")
    @SequenceGenerator(name = "seq_password_reset_token", sequenceName = "seq_password_reset_token_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_password_reset_token")
    private Long idPasswordResetToken;
    @Column(name = "password_reset_token")
    private String password_reset_token;
    @Column(name = "date_expiration")
    private Date dateExpiration;
    @Column(name = "used")
    private Boolean used;
    @ManyToOne()
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    private Utilisateur idUtilisateur;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); }
}
