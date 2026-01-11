package com.jco.bankbackend.dto;

import lombok.Data;

import java.util.Date;

@Data
public class CompteBancaireDTO {
    private Long idCompteBancaire;
    private String numero;
    private Double solde;
    private String device;
    private String type;
    private Date dateOuverture;
    private String statut;
    private UtilisateurDTO idUtilisateur;
}
