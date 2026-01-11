package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.NotificationDTO;
import com.jco.bankbackend.entity.Notification;
import com.jco.bankbackend.service.serviceImpl.NotificationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/notification")
@CrossOrigin("*")
public class NotificationController {
    NotificationServiceImpl notificationServiceImpl;
    @Autowired
    public NotificationController(NotificationServiceImpl notificationServiceImpl){
        this.notificationServiceImpl = notificationServiceImpl;
    }

    @GetMapping("/all")
    public List<NotificationDTO> getAll(){
        return notificationServiceImpl.findAll();
    }

    @PostMapping("/save")
    public NotificationDTO save(@RequestBody Notification notification){
        return notificationServiceImpl.save(notification);
    }

    @PostMapping("/update")
    public NotificationDTO update(@RequestBody Notification notification){
        return notificationServiceImpl.update(notification);
    }

    @PostMapping("/delete")
    public NotificationDTO delete(@RequestBody  Notification notification){
        return notificationServiceImpl.delete(notification);
    }

    @PostMapping("/delete/{idNotification}")
    public NotificationDTO deleteById(@PathVariable Long idNotification){
        return notificationServiceImpl.deleteById(idNotification);
    }

    @PostMapping("/find/{idNotification}")
    public NotificationDTO findById(@PathVariable Long idNotification){
        return notificationServiceImpl.deleteById(idNotification);
    }

}
