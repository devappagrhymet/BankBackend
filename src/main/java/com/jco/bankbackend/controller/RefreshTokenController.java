package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.RefreshTokenDTO;
import com.jco.bankbackend.entity.RefreshToken;
import com.jco.bankbackend.service.serviceImpl.RefreshTokenServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/refresh_token")
@CrossOrigin("*")
public class RefreshTokenController {
    RefreshTokenServiceImpl refreshTokenServiceImpl;
    @Autowired
    public RefreshTokenController(RefreshTokenServiceImpl refreshTokenServiceImpl){
        this.refreshTokenServiceImpl = refreshTokenServiceImpl;
    }

    @GetMapping("/all")
    public List<RefreshTokenDTO> getAll(){
        return refreshTokenServiceImpl.findAll();
    }

    @PostMapping("/save")
    public RefreshTokenDTO save(@RequestBody RefreshToken refreshToken){
        return refreshTokenServiceImpl.save(refreshToken);
    }

    @PostMapping("/update")
    public RefreshTokenDTO update(@RequestBody RefreshToken refreshToken){
        return refreshTokenServiceImpl.update(refreshToken);
    }

    @PostMapping("/delete")
    public RefreshTokenDTO delete(@RequestBody RefreshToken refreshToken){
        return refreshTokenServiceImpl.delete(refreshToken);
    }

    @GetMapping("/delete/{idRefreshToken}")
    public RefreshTokenDTO deleteById(@PathVariable Long idRefreshToken){
        return refreshTokenServiceImpl.deleteById(idRefreshToken);
    }

    @GetMapping("/find/{idRefreshToken}")
    public RefreshTokenDTO findById(@PathVariable Long idRefreshToken){
        return refreshTokenServiceImpl.findById(idRefreshToken);
    }

}
