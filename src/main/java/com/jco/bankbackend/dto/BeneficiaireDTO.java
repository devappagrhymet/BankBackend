package com.jco.bankbackend.dto;

import lombok.Data;

@Data
public class BeneficiaireDTO {
    private Long idBeneficiaire;
    private String nomBeneficiaire;
    private String ribIban;
    private String alias;
    private UtilisateurDTO idUtilisateur;
}
