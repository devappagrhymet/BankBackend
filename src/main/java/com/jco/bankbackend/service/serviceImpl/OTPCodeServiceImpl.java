package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.OTPCodeDTO;
import com.jco.bankbackend.entity.OTPCode;
import com.jco.bankbackend.mapping.OTPCodeMapping;
import com.jco.bankbackend.repository.OTPCodeRepository;
import com.jco.bankbackend.service.OTPCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OTPCodeServiceImpl implements OTPCodeService {
    OTPCodeRepository otpCodeRepository;
    OTPCodeMapping otpCodeMapping;
    @Autowired
    public OTPCodeServiceImpl(OTPCodeRepository otpCodeRepository, OTPCodeMapping otpCodeMapping){
        this.otpCodeRepository = otpCodeRepository;
        this.otpCodeMapping = otpCodeMapping;
    }

    @Override
    public List<OTPCodeDTO> findAll() {
        List<OTPCode> otpCodes = otpCodeRepository.findAll();
        return otpCodes.stream().map(o->otpCodeMapping.toOTPCodeDTO(o)).collect(Collectors.toList());
    }

    @Override
    public OTPCodeDTO findById(Long idOTPCode) {
        OTPCode otpCode = otpCodeRepository.findById(idOTPCode).orElse(null);
        return otpCodeMapping.toOTPCodeDTO(otpCode);
    }

    @Override
    public OTPCodeDTO save(OTPCode otpCode) {
        OTPCode otpCode1 = otpCodeRepository.save(otpCode);
        return otpCodeMapping.toOTPCodeDTO(otpCode1);
    }

    @Override
    public OTPCodeDTO update(OTPCode otpCode) {
        OTPCode otpCode1 = otpCodeRepository.save(otpCode);
        return otpCodeMapping.toOTPCodeDTO(otpCode1);
    }

    @Override
    public OTPCodeDTO delete(OTPCode otpCode) {
        otpCodeRepository.delete(otpCode);
        return otpCodeMapping.toOTPCodeDTO(otpCode);
    }

    @Override
    public OTPCodeDTO deleteById(Long idOTPCode) {
        OTPCode otpCode = otpCodeRepository.findById(idOTPCode).orElse(null);
        otpCodeRepository.deleteById(idOTPCode);
        return otpCodeMapping.toOTPCodeDTO(otpCode);
    }
}
