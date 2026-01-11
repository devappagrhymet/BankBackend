package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.OTPCodeDTO;
import com.jco.bankbackend.entity.OTPCode;

import java.util.List;

public interface OTPCodeService {
    public List<OTPCodeDTO> findAll();
    public OTPCodeDTO findById(Long idOTPCode);
    public OTPCodeDTO save(OTPCode otpCode);
    public OTPCodeDTO update(OTPCode otpCode);
    public OTPCodeDTO delete(OTPCode otpCode);

    public OTPCodeDTO deleteById(Long idOTPCode);
}
