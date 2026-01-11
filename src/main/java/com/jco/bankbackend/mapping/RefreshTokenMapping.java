package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.RefreshTokenDTO;
import com.jco.bankbackend.entity.RefreshToken;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class RefreshTokenMapping {
    public RefreshTokenDTO toRefreshTokenDTO(RefreshToken refreshToken){
        if (refreshToken==null){
            return null;
        }
        RefreshTokenDTO refreshTokenDTO = new RefreshTokenDTO();
        BeanUtils.copyProperties(refreshToken, refreshTokenDTO);
        return refreshTokenDTO;
    }
    public RefreshToken toRefreshToken(RefreshTokenDTO refreshTokenDTO){
        if (refreshTokenDTO==null){
            return null;
        }
        RefreshToken refreshToken = new RefreshToken();
        BeanUtils.copyProperties(refreshTokenDTO, refreshToken);
        return refreshToken;
    }
}
