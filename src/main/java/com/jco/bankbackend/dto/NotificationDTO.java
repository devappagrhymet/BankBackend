package com.jco.bankbackend.dto;

import lombok.Data;

@Data
public class NotificationDTO {
    private Long idNotification;
    private String messageNotification;
    private String TypeNotification;
    private String canalNotification;
    private String statutLecture;
    private UtilisateurDTO idUtilisateur;
}
