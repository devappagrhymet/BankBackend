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
@Entity(name = "bbanking_releve")
public class Releve implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_releve")
    @SequenceGenerator(name = "seq_releve", sequenceName = "seq_releve_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_releve")
    private Long idReleve;
    @Column(name = "periode_mois")
    private String periodeMois;
    @Column(name = "periode_annee")
    private String periodeAnnee;
    @Column(name = "total_credit")
    private Double totalCredit;
    @Column(name = "total_debit")
    private Double totalDebit;
    @Column(name = "solde_debut_periode")
    private Double soldeDebutPeriode;
    @Column(name = "solde_fin_periode")
    private Double soldeFinPeriode;
    @Column(name = "date_generation")
    private Date dateGeneration;
    @Column(name = "chemin_fichier")
    private String cheminFichier;
    @ManyToOne
    @JoinColumn(name = "id_compte_bancaire", referencedColumnName = "id_compte_bancaire")
    private CompteBancaire idCompteBancaire;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate public void preUpdate() { updatedAt = LocalDateTime.now(); }
}
