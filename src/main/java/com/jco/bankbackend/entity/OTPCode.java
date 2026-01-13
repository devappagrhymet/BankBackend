package com.jco.bankbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"code"}))
@Entity(name="bbanking_otp_code")
public class OTPCode implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "seq_otp_code")
    @SequenceGenerator(name = "seq_otp_code", sequenceName = "seq_otp_code_id", initialValue = 1, allocationSize = 1)
    @Column(name="id_otp_code")
    private Long idOtp;
    @Column(name = "code")
    private String code;
    @Column(name = "date_generation")
    private Date dateGeneration;
    @Column(name = "date_expiration")
    private Date dateExpiration;
    @Column(name = "expire")
    private Boolean expire;
    @ManyToOne()
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    private Utilisateur idUtilisateur;
}
