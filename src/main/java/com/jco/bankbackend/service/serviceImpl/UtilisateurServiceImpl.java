package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.UtilisateurDTO;
import com.jco.bankbackend.entity.Utilisateur;
import com.jco.bankbackend.mapping.UtilisateurMapping;
import com.jco.bankbackend.repository.UtilisateurRepository;
import com.jco.bankbackend.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {
    UtilisateurRepository utilisateurRepository;
    UtilisateurMapping utilisateurMapping;
    @Autowired
    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository, UtilisateurMapping utilisateurMapping){
        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurMapping = utilisateurMapping;
    }

    @Override
    public List<UtilisateurDTO> findAll(){
        List<Utilisateur> utilisateurs = utilisateurRepository.findAll(Sort.by("nom"));
        return utilisateurs.stream().map(u->utilisateurMapping.toUtilisateurDTO(u)).collect(Collectors.toList());
    }

    @Override
    public UtilisateurDTO findById(Long idUtilsateur){
        Utilisateur utilisateur = utilisateurRepository.findById(idUtilsateur).orElse(null);
        return utilisateurMapping.toUtilisateurDTO(utilisateur);
    }
    @Override
    public UtilisateurDTO save(Utilisateur utilisateur){
        Utilisateur utilisateur1= utilisateurRepository.save(utilisateur);
        return utilisateurMapping.toUtilisateurDTO(utilisateur1);
    }
    @Override
    public UtilisateurDTO update(Utilisateur utilisateur){
        Utilisateur utilisateur1= utilisateurRepository.save(utilisateur);
        return utilisateurMapping.toUtilisateurDTO(utilisateur1);
    }
    @Override
    public UtilisateurDTO delete(Utilisateur utilisateur){
        utilisateurRepository.delete(utilisateur);
        return utilisateurMapping.toUtilisateurDTO(utilisateur);
    }
    @Override
    public UtilisateurDTO deleteById(Long idUtilisateur){
        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur).orElse(null);
        utilisateurRepository.deleteById(idUtilisateur);
        return utilisateurMapping.toUtilisateurDTO(utilisateur);
    }

}
