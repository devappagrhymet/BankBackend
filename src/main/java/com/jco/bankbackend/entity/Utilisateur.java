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

@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"email_utilisateur"}))
@Entity(name = "bbanking_utilisateur")
public class Utilisateur implements Serializable {

    public Utilisateur() {
    }

    public Utilisateur(Long idUtilisateur, String nom, String prenom, String email, String telephone, String motDePasse, TypePieceIdentite typePieceIdentite, String numeroPieceIdentite, Role role, Boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.idUtilisateur = idUtilisateur;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.motDePasse = motDePasse;
        this.typePieceIdentite = typePieceIdentite;
        this.numeroPieceIdentite = numeroPieceIdentite;
        this.role = role;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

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

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public TypePieceIdentite getTypePieceIdentite() {
        return typePieceIdentite;
    }

    public void setTypePieceIdentite(TypePieceIdentite typePieceIdentite) {
        this.typePieceIdentite = typePieceIdentite;
    }

    public String getNumeroPieceIdentite() {
        return numeroPieceIdentite;
    }

    public void setNumeroPieceIdentite(String numeroPieceIdentite) {
        this.numeroPieceIdentite = numeroPieceIdentite;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @PrePersist public void prePersist() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate public void preUpdate() { updatedAt = LocalDateTime.now(); }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
