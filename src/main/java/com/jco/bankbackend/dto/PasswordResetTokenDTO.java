package com.jco.bankbackend.dto;

import com.jco.bankbackend.entity.Utilisateur;
import lombok.Data;

import java.util.Date;
@Data
public class PasswordResetTokenDTO {
    private Long idPasswordResetToken;
    private String password_reset_token;
    private Date dateExpiration;
    private Boolean used;
    private UtilisateurDTO idUtilisateur;
}
