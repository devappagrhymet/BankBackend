package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.RefreshTokenDTO;
import com.jco.bankbackend.entity.RefreshToken;

import java.util.List;

public interface RefreshTokenService {
    public List<RefreshTokenDTO> findAll();
    public RefreshTokenDTO findById(Long idRefreshToken);
    public RefreshTokenDTO save(RefreshToken refreshToken);
    public RefreshTokenDTO update(RefreshToken refreshToken);
    public RefreshTokenDTO delete(RefreshToken refreshToken);

    public RefreshTokenDTO deleteById(Long idRefreshToken);
}
