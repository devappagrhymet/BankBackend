package com.jco.bankbackend.dto;

import com.jco.bankbackend.entity.Utilisateur;
import lombok.Data;

import java.util.Date;
@Data
public class RefreshTokenDTO {
    private Long idRefreshToken;
    private String refreshToken;
    private Date dateExpiration;
    private Boolean revoked;
    private UtilisateurDTO idUtilisateur;
}
