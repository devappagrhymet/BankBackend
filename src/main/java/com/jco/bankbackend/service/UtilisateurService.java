package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.UtilisateurDTO;
import com.jco.bankbackend.entity.Utilisateur;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface UtilisateurService {
    public List<UtilisateurDTO> findAll();
    public UtilisateurDTO findById(Long idUtilsateur);
    public UtilisateurDTO save(Utilisateur utilisateur);
    public UtilisateurDTO update(Utilisateur utilisateur);
    public UtilisateurDTO delete(Utilisateur utilisateur);
    public UtilisateurDTO deleteById(Long idUtilisateur);
}
