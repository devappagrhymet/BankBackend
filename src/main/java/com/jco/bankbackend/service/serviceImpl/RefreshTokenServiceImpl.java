package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.RefreshTokenDTO;
import com.jco.bankbackend.entity.RefreshToken;
import com.jco.bankbackend.mapping.RefreshTokenMapping;
import com.jco.bankbackend.repository.RefreshTokenRepository;
import com.jco.bankbackend.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {
    RefreshTokenRepository refreshTokenRepository;
    RefreshTokenMapping refreshTokenMapping;
    @Autowired
    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository, RefreshTokenMapping refreshTokenMapping){
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenMapping =refreshTokenMapping;
    }
    @Override
    public List<RefreshTokenDTO> findAll() {
        List<RefreshToken> refreshTokens = refreshTokenRepository.findAll();
        return refreshTokens.stream().map(r->refreshTokenMapping.toRefreshTokenDTO(r)).collect(Collectors.toList());
    }

    @Override
    public RefreshTokenDTO findById(Long idRefreshToken) {
        RefreshToken refreshToken =refreshTokenRepository.findById(idRefreshToken).orElse(null);
        return refreshTokenMapping.toRefreshTokenDTO(refreshToken);
    }

    @Override
    public RefreshTokenDTO save(RefreshToken refreshToken) {
        RefreshToken refreshToken1 = refreshTokenRepository.save(refreshToken);
        return refreshTokenMapping.toRefreshTokenDTO(refreshToken1);
    }

    @Override
    public RefreshTokenDTO update(RefreshToken refreshToken) {
        RefreshToken refreshToken1 = refreshTokenRepository.save(refreshToken);
        return refreshTokenMapping.toRefreshTokenDTO(refreshToken1);
    }

    @Override
    public RefreshTokenDTO delete(RefreshToken refreshToken) {
        refreshTokenRepository.delete(refreshToken);
        return refreshTokenMapping.toRefreshTokenDTO(refreshToken);
    }

    @Override
    public RefreshTokenDTO deleteById(Long idRefreshToken) {
        RefreshToken refreshToken = refreshTokenRepository.findById(idRefreshToken).orElse(null);
        refreshTokenRepository.deleteById(idRefreshToken);
        return refreshTokenMapping.toRefreshTokenDTO(refreshToken);
    }
}
