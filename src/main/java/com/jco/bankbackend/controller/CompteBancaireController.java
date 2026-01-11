package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.CompteBancaireDTO;
import com.jco.bankbackend.entity.CompteBancaire;
import com.jco.bankbackend.service.serviceImpl.CompteBancaireServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compte_bancaire")
@CrossOrigin("*")
public class CompteBancaireController {
    CompteBancaireServiceImpl compteBancaireServiceImpl;
    @Autowired
    public CompteBancaireController(CompteBancaireServiceImpl compteBancaireServiceImpl){
        this.compteBancaireServiceImpl = compteBancaireServiceImpl;
    }

    @GetMapping("/all")
    public List<CompteBancaireDTO> getAll(){
        return compteBancaireServiceImpl.findAll();
    }

    @PostMapping("/save")
    public CompteBancaireDTO save(@RequestBody CompteBancaire compteBancaire){
        return compteBancaireServiceImpl.save(compteBancaire);
    }

    @PostMapping("/update")
    public CompteBancaireDTO update(@RequestBody CompteBancaire compteBancaire){
        return compteBancaireServiceImpl.save(compteBancaire);
    }

    @PostMapping("/delete")
    public CompteBancaireDTO delete(@RequestBody CompteBancaire compteBancaire){
        return compteBancaireServiceImpl.delete(compteBancaire);
    }

    @GetMapping("/delete/{idCompteBancaire}")
    public CompteBancaireDTO deleteById(@PathVariable Long idCompteBancaire){
        return compteBancaireServiceImpl.deleteById(idCompteBancaire);
    }

    @GetMapping("/find/{idCompteBancaire}")
    public CompteBancaireDTO findById(@PathVariable Long idCompteBancaire){
        return compteBancaireServiceImpl.findById(idCompteBancaire);
    }

}
