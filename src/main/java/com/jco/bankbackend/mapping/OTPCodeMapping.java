package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.OTPCodeDTO;
import com.jco.bankbackend.entity.OTPCode;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class OTPCodeMapping {
    public OTPCodeDTO toOTPCodeDTO(OTPCode otpCode){
        if(otpCode==null){
            return null;
        }
        OTPCodeDTO otpCodeDTO = new OTPCodeDTO();
        BeanUtils.copyProperties(otpCode, otpCodeDTO);
        return otpCodeDTO;
    }
    public OTPCode toOTPCode(OTPCodeDTO otpCodeDTO){
        OTPCode otpCode = new OTPCode();
        BeanUtils.copyProperties(otpCodeDTO, otpCode);
        return otpCode;
    }
}
