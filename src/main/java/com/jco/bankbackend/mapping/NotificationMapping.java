package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.NotificationDTO;
import com.jco.bankbackend.entity.Notification;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapping {
    public NotificationDTO toNotificationDTO(Notification notification){
        if (notification==null){
            return null;
        }
        NotificationDTO notificationDTO = new NotificationDTO();
        BeanUtils.copyProperties(notification, notificationDTO);
        return notificationDTO;
    }
    public Notification toNotification(NotificationDTO notificationDTO){
        if (notificationDTO==null){
            return null;
        }
        Notification notification = new Notification();
        BeanUtils.copyProperties(notificationDTO, notification);
        return notification;
    }
}
