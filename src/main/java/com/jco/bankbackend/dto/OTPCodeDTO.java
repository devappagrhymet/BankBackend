package com.jco.bankbackend.dto;

import com.jco.bankbackend.entity.Utilisateur;
import lombok.Data;

import java.util.Date;
@Data
public class OTPCodeDTO {
    private Long idOtp;
    private String code;
    private Date dateGeneration;
    private Date dateExpiration;
    private Boolean expire;
    private UtilisateurDTO idUtilisateur;
}
