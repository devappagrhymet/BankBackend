package com.jco.bankbackend.dto;

import com.jco.bankbackend.entity.CompteBancaire;
import lombok.Data;

import java.util.Date;
@Data
public class ReleveDTO {
    private Long idReleve;
    private String periodeMois;
    private String periodeAnnee;
    private Double totalCredit;
    private Double totalDebit;
    private Double soldeDebutPeriode;
    private Double soldeFinPeriode;
    private Date dateGeneration;
    private String cheminFichier;
    private CompteBancaireDTO idCompteBancaire;
}
