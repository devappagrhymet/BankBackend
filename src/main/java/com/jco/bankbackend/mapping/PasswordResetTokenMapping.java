package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.PasswordResetTokenDTO;
import com.jco.bankbackend.entity.PasswordResetToken;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class PasswordResetTokenMapping {
    public PasswordResetTokenDTO toPasswordResetTokenDTO(PasswordResetToken passwordResetToken){
        if (passwordResetToken==null){
            return null;
        }
        PasswordResetTokenDTO passwordResetTokenDTO = new PasswordResetTokenDTO();
        BeanUtils.copyProperties(passwordResetToken, passwordResetTokenDTO);
        return passwordResetTokenDTO;
    }
    public PasswordResetToken toPasswordResetToken(PasswordResetTokenDTO passwordResetTokenDTO){
        if (passwordResetTokenDTO==null){
            return null;
        }
        PasswordResetToken passwordResetToken = new PasswordResetToken();
        BeanUtils.copyProperties(passwordResetTokenDTO, passwordResetToken);
        return passwordResetToken;
    }
}
