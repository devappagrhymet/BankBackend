package com.jco.bankbackend.dto;

import com.jco.bankbackend.entity.Utilisateur;
import com.jco.bankbackend.enumeration.CanalNotification;
import lombok.Data;

import java.util.Date;
@Data
public class AuditLogDTO {
    private Long idAuditLog;
    private String action;
    private String details;
    private Date dateAction;
    private String canal;
    private UtilisateurDTO idUtilisateur;
}
