package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.PasswordResetTokenDTO;
import com.jco.bankbackend.entity.PasswordResetToken;

import java.util.List;

public interface PasswordResetTokenService {
    public List<PasswordResetTokenDTO> findAll();
    public PasswordResetTokenDTO findById(Long idPasswordResetToken);
    public PasswordResetTokenDTO save(PasswordResetToken passwordResetToken);
    public PasswordResetTokenDTO update(PasswordResetToken passwordResetToken);
    public PasswordResetTokenDTO delete(PasswordResetToken passwordResetToken);

    public  PasswordResetTokenDTO deleteById(Long idPasswordResetToken);
}
