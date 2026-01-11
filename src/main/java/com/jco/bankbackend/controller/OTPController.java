package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.OTPCodeDTO;
import com.jco.bankbackend.entity.OTPCode;
import com.jco.bankbackend.service.serviceImpl.OTPCodeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/opt_code")
@CrossOrigin("*")
public class OTPController {
    OTPCodeServiceImpl otpCodeServiceImpl;
    @Autowired
    public OTPController(OTPCodeServiceImpl otpCodeServiceImpl){
        this.otpCodeServiceImpl = otpCodeServiceImpl;
    }

    @GetMapping("/all")
    public List<OTPCodeDTO> getAll(){
        return otpCodeServiceImpl.findAll();
    }

    @PostMapping("/save")
    public OTPCodeDTO save(@RequestBody OTPCode otpCode){
        return otpCodeServiceImpl.save(otpCode);
    }

    @PostMapping("/update")
    public OTPCodeDTO update(@RequestBody OTPCode otpCode){
        return otpCodeServiceImpl.update(otpCode);
    }

    @PostMapping("/delete")
    public OTPCodeDTO delete(@RequestBody OTPCode otpCode){
        return otpCodeServiceImpl.delete(otpCode);
    }

    @GetMapping("/delete/{idOTPCode}")
    public OTPCodeDTO deleteById(@PathVariable Long idOTPCode){
        return otpCodeServiceImpl.deleteById(idOTPCode);
    }

    @GetMapping("/find/{idOTPCode}")
    public OTPCodeDTO findById(@PathVariable Long idOTPCode){
        return otpCodeServiceImpl.findById(idOTPCode);
    }
}
