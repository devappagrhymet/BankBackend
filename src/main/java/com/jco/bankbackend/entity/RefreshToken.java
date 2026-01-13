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
@Entity(name="bbanking_refresh_token")
public class RefreshToken implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_refresh_token")
    @SequenceGenerator(name = "seq_refresh_token", sequenceName = "seq_refresh_token_id", initialValue = 1, allocationSize = 1)
    @JoinColumn(name = "id_refresh_token")
    private Long idRefreshToken;
    @Column(name="refresh_token")
    private String refreshToken;
    @Column(name="date_expiration")
    private Date dateExpiration;
    @Column(name = "revoked")
    private Boolean revoked;
    @ManyToOne()
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    private Utilisateur utilisateur;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); }

}
