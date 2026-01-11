package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.PasswordResetTokenDTO;
import com.jco.bankbackend.entity.PasswordResetToken;
import com.jco.bankbackend.mapping.PasswordResetTokenMapping;
import com.jco.bankbackend.repository.PasswordResetTokenRepository;
import com.jco.bankbackend.service.PasswordResetTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PasswordResetTokenServiceImpl implements PasswordResetTokenService {
    PasswordResetTokenRepository passwordResetTokenRepository;
    PasswordResetTokenMapping passwordResetTokenMapping;
    @Autowired
    public PasswordResetTokenServiceImpl(PasswordResetTokenRepository passwordResetTokenRepository, PasswordResetTokenMapping passwordResetTokenMapping){
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.passwordResetTokenMapping = passwordResetTokenMapping;
    }

    @Override
    public List<PasswordResetTokenDTO> findAll() {
        List<PasswordResetToken> passwordResetTokens = passwordResetTokenRepository.findAll();
        return passwordResetTokens.stream().map(p->passwordResetTokenMapping.toPasswordResetTokenDTO(p)).collect(Collectors.toList());
    }

    @Override
    public PasswordResetTokenDTO findById(Long idPasswordResetToken) {
        PasswordResetToken passwordResetToken = passwordResetTokenRepository.findById(idPasswordResetToken).orElse(null);
        return passwordResetTokenMapping.toPasswordResetTokenDTO(passwordResetToken);
    }

    @Override
    public PasswordResetTokenDTO save(PasswordResetToken passwordResetToken) {
        PasswordResetToken passwordResetToken1 = passwordResetTokenRepository.save(passwordResetToken);
        return passwordResetTokenMapping.toPasswordResetTokenDTO(passwordResetToken1);
    }

    @Override
    public PasswordResetTokenDTO update(PasswordResetToken passwordResetToken) {
        PasswordResetToken passwordResetToken1 = passwordResetTokenRepository.save(passwordResetToken);
        return passwordResetTokenMapping.toPasswordResetTokenDTO(passwordResetToken1);
    }

    @Override
    public PasswordResetTokenDTO delete(PasswordResetToken passwordResetToken) {
        passwordResetTokenRepository.delete(passwordResetToken);
        return passwordResetTokenMapping.toPasswordResetTokenDTO(passwordResetToken);
    }

    @Override
    public PasswordResetTokenDTO deleteById(Long idPasswordResetToken) {
        PasswordResetToken passwordResetToken = passwordResetTokenRepository.findById(idPasswordResetToken).orElse(null);
        passwordResetTokenRepository.deleteById(idPasswordResetToken);
        return passwordResetTokenMapping.toPasswordResetTokenDTO(passwordResetToken);
    }
}
