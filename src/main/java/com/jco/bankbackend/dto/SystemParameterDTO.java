package com.jco.bankbackend.dto;

import lombok.Data;

@Data
public class SystemParameterDTO {
    private Long idSystemParameter;
    private Double seuilOtp;
    private Double montantFraisFixe;
    private Double limiteJournaliere;
    private Double soldeInitialDefaut;
    private Boolean otpActive;
    private String deviseParDefaut;

}
