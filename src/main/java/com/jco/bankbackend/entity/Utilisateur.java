package com.jco.bankbackend.entity;

import com.jco.bankbackend.enumeration.Role;
import com.jco.bankbackend.enumeration.TypePieceIdentite;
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
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"email_utilisateur"}))
@Entity(name = "bbanking_utilisateur")
public class Utilisateur implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_utilisateur")
    @SequenceGenerator(name = "seq_utilisateur", sequenceName = "seq_utilisateur_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_utilisateur")
    private Long idUtilisateur;
    @Column(name = "nom_utilisateur")
    private String nom;
    @Column(name="prenom_utilisateur")
    private String prenom;
    @Column(name="email_utilisateur")
    private String email;
    @Column(name="telephone_utiisateur")
    private String telephone;
    @Column(name="mot_de_passe_utilisateur")
    private String motDePasse;
    @Enumerated(EnumType.STRING)
    @Column(name="type_piece_identite")
    private TypePieceIdentite typePieceIdentite;
    @Column(name="numero_piece_identite")
    private String numeroPieceIdentite;
    @Enumerated(EnumType.STRING)
    @Column(name = "role_utilisateur")
    private Role role;
    @Column(name="active_utilisateur")
    private Boolean active;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate public void preUpdate() { updatedAt = LocalDateTime.now(); }
}
