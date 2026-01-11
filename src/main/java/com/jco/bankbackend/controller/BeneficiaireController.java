package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.BeneficiaireDTO;
import com.jco.bankbackend.entity.Beneficiaire;
import com.jco.bankbackend.service.serviceImpl.BeneficiaireServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beneficiaire")
@CrossOrigin("*")
public class BeneficiaireController {
    BeneficiaireServiceImpl beneficiaireServiceImpl;
    @Autowired
    public BeneficiaireController(BeneficiaireServiceImpl beneficiaireServiceImpl){
        this.beneficiaireServiceImpl = beneficiaireServiceImpl;
    }

    @GetMapping("/all")
    public List<BeneficiaireDTO> getAll(){
        return beneficiaireServiceImpl.findAll();
    }

    @PostMapping("/save")
    public BeneficiaireDTO save(@RequestBody Beneficiaire beneficiaire){
        return beneficiaireServiceImpl.save(beneficiaire);
    }

    @PostMapping("/update")
    public BeneficiaireDTO update(@RequestBody Beneficiaire beneficiaire){
        return beneficiaireServiceImpl.update(beneficiaire);
    }

    @PostMapping("/delete")
    public BeneficiaireDTO delete(@RequestBody Beneficiaire beneficiaire){
        return beneficiaireServiceImpl.delete(beneficiaire);
    }

    @GetMapping("/delete/{idBeneficiaire}")
    public BeneficiaireDTO deleteById(@PathVariable Long idBeneficiaire){
        return beneficiaireServiceImpl.deleteById(idBeneficiaire);
    }

    @GetMapping("/find/{idBeneficiaire}")
    public BeneficiaireDTO findById(@PathVariable Long idBeneficiaire){
        return beneficiaireServiceImpl.findById(idBeneficiaire);
    }

}
