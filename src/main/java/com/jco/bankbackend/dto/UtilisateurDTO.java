package com.jco.bankbackend.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UtilisateurDTO implements Serializable {
    private Long idUtilisateur;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String typePieceIdentite;
    private String numeroPieceIdentite;
    private String role;
    private Boolean active;
}
