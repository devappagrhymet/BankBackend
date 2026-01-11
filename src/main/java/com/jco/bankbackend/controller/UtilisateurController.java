package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.UtilisateurDTO;
import com.jco.bankbackend.entity.Utilisateur;
import com.jco.bankbackend.service.serviceImpl.UtilisateurServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/utilisateur")
@CrossOrigin("*")
public class UtilisateurController {

    UtilisateurServiceImpl utilisateurServiceImpl;
    @Autowired
    public UtilisateurController(UtilisateurServiceImpl utilisateurServiceImpl){
        this.utilisateurServiceImpl = utilisateurServiceImpl;
    }

    @GetMapping("all")
    public List<UtilisateurDTO> getAll(){
        return utilisateurServiceImpl.findAll();
    }

    @PostMapping("/save")
    public UtilisateurDTO save(@RequestBody Utilisateur utilisateur){
        return utilisateurServiceImpl.save(utilisateur);
    }

    @PostMapping("/update")
    public UtilisateurDTO update(@RequestBody Utilisateur utilisateur){
        return utilisateurServiceImpl.save(utilisateur);
    }

    @PostMapping("/delete")
    public UtilisateurDTO delete(@RequestBody Utilisateur utilisateur){
        return utilisateurServiceImpl.delete(utilisateur);
    }

    @GetMapping("/delete/{idUtilisateur}")
    public UtilisateurDTO deleteById(@PathVariable Long idUtilisateur){
        return utilisateurServiceImpl.deleteById(idUtilisateur);
    }

    @GetMapping("/find/{idUtilisateur}")
    public UtilisateurDTO findById(@PathVariable Long idUtilisateur){
        return utilisateurServiceImpl.findById(idUtilisateur);
    }

}
