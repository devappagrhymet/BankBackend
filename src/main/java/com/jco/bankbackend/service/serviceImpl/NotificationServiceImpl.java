package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.NotificationDTO;
import com.jco.bankbackend.entity.Notification;
import com.jco.bankbackend.mapping.NotificationMapping;
import com.jco.bankbackend.repository.NotificationRepository;
import com.jco.bankbackend.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationServiceImpl implements NotificationService {
    NotificationRepository notificationRepository;
    NotificationMapping notificationMapping;
    @Autowired
    public NotificationServiceImpl(NotificationRepository notificationRepository, NotificationMapping notificationMapping){
        this.notificationRepository = notificationRepository;
        this.notificationMapping = notificationMapping;
    }
    @Override
    public List<NotificationDTO> findAll() {
        List<Notification> notifications = notificationRepository.findAll();
        return notifications.stream().map(n->notificationMapping.toNotificationDTO(n)).collect(Collectors.toList());
    }

    @Override
    public NotificationDTO findById(Long idNotification) {
        Notification notification = notificationRepository.findById(idNotification).orElse(null);
        return notificationMapping.toNotificationDTO(notification);
    }

    @Override
    public NotificationDTO save(Notification notification) {
        Notification notification1 = notificationRepository.save(notification);
        return notificationMapping.toNotificationDTO(notification1);
    }

    @Override
    public NotificationDTO update(Notification notification) {
        Notification notification1 = notificationRepository.save(notification);
        return notificationMapping.toNotificationDTO(notification1);
    }

    @Override
    public NotificationDTO delete(Notification notification) {
        notificationRepository.delete(notification);
        return notificationMapping.toNotificationDTO(notification);
    }

    @Override
    public NotificationDTO deleteById(Long idNotification) {
        Notification notification = notificationRepository.findById(idNotification).orElse(null);
        notificationRepository.deleteById(idNotification);
        return notificationMapping.toNotificationDTO(notification);
    }
}
