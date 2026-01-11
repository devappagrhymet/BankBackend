package com.jco.bankbackend.dto;

import lombok.Data;

import java.util.Date;
@Data
public class TransactionDTO {
    private Long idTransaction;
    private Date dateTransaction;
    private Double montantTransaction;
    private String typeTransaction;
    private String operation;
    private String statutTransaction;
    private Double fraisTransaction;
    private String referenceTransaction;
    private CompteBancaireDTO idCompteBancaireSource;
    private CompteBancaireDTO idCompteBancaireDestination;

}
