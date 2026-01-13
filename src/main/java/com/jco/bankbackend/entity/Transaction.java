package com.jco.bankbackend.entity;

import com.jco.bankbackend.enumeration.Operation;
import com.jco.bankbackend.enumeration.StatutTransaction;
import com.jco.bankbackend.enumeration.TypeTransaction;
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
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"reference_transaction"}))
@Entity(name = "bbanking_transaction")
public class Transaction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_transaction")
    @SequenceGenerator(name = "seq_transaction", sequenceName = "seq_transaction_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_transaction")
    private Long idTransaction;
    @Column(name = "date_transaction")
    private Date dateTransaction;
    @Column(name = "montant_transaction")
    private Double montantTransaction;
    @Enumerated(EnumType.STRING)
    @Column(name = "type_transaction")
    private TypeTransaction typeTransaction;
    @Enumerated(EnumType.STRING)
    @Column(name = "operation")
    private Operation operation;
    @Enumerated(EnumType.STRING)
    @Column(name = "statut_transaction")
    private StatutTransaction statutTransaction;
    @Column(name="frais_transaction")
    private Double fraisTransaction;
    @Column(name = "reference_transaction")
    private String referenceTransaction;
    @ManyToOne
    @JoinColumn(name = "id_compte_bancaire_source", referencedColumnName = "id_compte_bancaire")
    private CompteBancaire idCompteBancaireSource;
    @ManyToOne
    @JoinColumn(name = "id_compte_bancaire_destination", referencedColumnName = "id_compte_bancaire")
    private CompteBancaire idCompteBancaireDestination;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate public void preUpdate() { updatedAt = LocalDateTime.now(); }
}
