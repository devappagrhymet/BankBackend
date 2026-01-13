package com.jco.bankbackend.entity;

import com.jco.bankbackend.enumeration.CanalNotification;
import com.jco.bankbackend.enumeration.StatutLecture;
import com.jco.bankbackend.enumeration.TypeNotification;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "bbanking_notification")
public class Notification implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_notification")
    @SequenceGenerator(name = "seq_notification", sequenceName = "seq_notification_id", initialValue = 1, allocationSize = 1)
    @Column(name = "id_notification")
    private Long idNotification;
    @Column(name = "message_notification")
    private String messageNotification;
    @Column(name = "type_notification")
    private TypeNotification TypeNotification;
    @Column(name = "canal_notifification")
    private CanalNotification canalNotification;
    @Column(name = "statut_lecture")
    private StatutLecture statutLecture;
    @ManyToOne()
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    private Utilisateur idUtilisateur;
}
