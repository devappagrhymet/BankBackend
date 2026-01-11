package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.NotificationDTO;
import com.jco.bankbackend.entity.Notification;

import java.util.List;

public interface NotificationService {
    public List<NotificationDTO> findAll();
    public NotificationDTO findById(Long idNotification);
    public NotificationDTO save(Notification notification);
    public NotificationDTO update(Notification notification);
    public NotificationDTO delete(Notification notification);

    public NotificationDTO deleteById(Long idNotification);
}
