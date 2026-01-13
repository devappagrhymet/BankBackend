package com.jco.bankbackend.entity;

import com.jco.bankbackend.enumeration.CanalNotification;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "bbanking_audit_log")
public class AuditLog implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_audit_log")
    @SequenceGenerator(name = "seq_audit_log", sequenceName = "seq_audit_log_id", initialValue = 1, allocationSize = 1)
    @Column(name="id_audit_log")
    private Long idAuditLog;
    @Column(name = "action")
    private String action;
    @Column(name = "details")
    private String details;
    @Column(name="date_action")
    private Date dateAction;
    @Enumerated(EnumType.STRING)
    @Column(name = "canal_audit_log")
    private CanalNotification canal;
    @ManyToOne()
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    private Utilisateur idUtilisateur;
}
