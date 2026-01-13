package com.jco.bankbackend.entity;

import com.jco.bankbackend.enumeration.Device;
import com.jco.bankbackend.enumeration.Status;
import com.jco.bankbackend.enumeration.TypeCompteBancaire;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"numero_compte_bancaire"}) )
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity(name = "bbanking_compte_bancaire")
public class CompteBancaire implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_compte_bancaire")
    @SequenceGenerator(name = "seq_compte_bancaire", sequenceName = "seq_compte_bancaire_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_compte_bancaire")
    private Long idCompteBancaire;
    @Column(name = "numero_compte_bancaire")
    private String numero;
    @Column(name="solde_compte_bancaire")
    private Double solde;
    @Enumerated(EnumType.STRING)
    @Column(name = "devise_compte_bancaire")
    private Device device;
    @Enumerated(EnumType.STRING)
    @Column(name = "type_compte_bancaire")
    private TypeCompteBancaire type;
    @Column(name = "date_ouverture_compte_bancaire")
    private Date dateOuverture;
    @Enumerated(EnumType.STRING)
    @Column(name = "statut_compte_banciare")
    private Status statut;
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
