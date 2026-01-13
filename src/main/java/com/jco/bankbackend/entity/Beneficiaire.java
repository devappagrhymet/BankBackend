package com.jco.bankbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"rib_iban"}))
@Entity(name = "bbanking_beneficiaire")
public class Beneficiaire implements Serializable {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO, generator = "seq_beneficiaire")
    @SequenceGenerator(name="seq_beneficiaire", sequenceName = "seq_beneficiaire_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_beneficiaire")
    private Long idBeneficiaire;
    @Column(name = "nom_beneficiaire")
    private String nomBeneficiaire;
    @Column(name = "rib_iban")
    private String ribIban;
    @Column(name = "alias")
    private String alias;
    @ManyToOne()
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    private Utilisateur idUtilisateur;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate public void preUpdate() { updatedAt = LocalDateTime.now(); }

}
