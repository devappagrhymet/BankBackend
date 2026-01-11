package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.PasswordResetTokenDTO;
import com.jco.bankbackend.entity.PasswordResetToken;
import com.jco.bankbackend.service.serviceImpl.PasswordResetTokenServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/password_reset_token")
@CrossOrigin("*")
public class PasswordResetTokenController {
    PasswordResetTokenServiceImpl passwordResetTokenServiceImpl;
    @Autowired
    public PasswordResetTokenController(PasswordResetTokenServiceImpl passwordResetTokenServiceImpl){
        this.passwordResetTokenServiceImpl = passwordResetTokenServiceImpl;
    }

    @GetMapping("/all")
    public List<PasswordResetTokenDTO> getAll(){
        return passwordResetTokenServiceImpl.findAll();
    }

    @PostMapping("/save")
    public PasswordResetTokenDTO save(@RequestBody PasswordResetToken passwordResetToken){
        return passwordResetTokenServiceImpl.save(passwordResetToken);
    }

    @PostMapping("/update")
    public PasswordResetTokenDTO update(@RequestBody PasswordResetToken passwordResetToken){
        return passwordResetTokenServiceImpl.update(passwordResetToken);
    }

    @PostMapping("/delete")
    public PasswordResetTokenDTO delete(@RequestBody PasswordResetToken passwordResetToken){
        return passwordResetTokenServiceImpl.delete(passwordResetToken);
    }

    @GetMapping("/delete/{idPasswordResetToken}")
    public PasswordResetTokenDTO deleteById(@PathVariable Long idPasswordResetToken){
        return passwordResetTokenServiceImpl.deleteById(idPasswordResetToken);
    }

    @GetMapping("/find/{idPasswordResetToken}")
    public PasswordResetTokenDTO findById(@PathVariable Long idPasswordResetToken){
        return passwordResetTokenServiceImpl.findById(idPasswordResetToken);
    }

}
