package com.jco.bankbackend.entity;

import com.jco.bankbackend.enumeration.Device;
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
@Entity(name = "bbanking_system_parameter")
public class SystemParameter implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_system_parameter")
    @SequenceGenerator(name = "seq_system_parameter", sequenceName = "seq_system_parameter_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_system_parameter")
    private Long idSystemParameter;
    @Column(name = "seuil_otp")
    private Double seuilOtp;
    @Column(name="montant_frais_fixe")
    private Double montantFraisFixe;
    @Column(name = "limite_jounaliere")
    private Double limiteJournaliere;
    @Column(name = "solde_initial_defaut")
    private Double soldeInitialDefaut;
    @Column(name="otp_active")
    private Boolean otpActive;
    @Enumerated(EnumType.STRING)
    @Column(name = "devise_par_defaut")
    private Device deviseParDefaut;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate public void preUpdate() { updatedAt = LocalDateTime.now(); }
}
