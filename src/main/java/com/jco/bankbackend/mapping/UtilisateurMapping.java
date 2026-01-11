package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.UtilisateurDTO;
import com.jco.bankbackend.entity.Utilisateur;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapping {
    public UtilisateurDTO toUtilisateurDTO(Utilisateur utilisateur){
        if (utilisateur==null){
            return null;
        }
        UtilisateurDTO utilisateurDTO = new UtilisateurDTO();
        BeanUtils.copyProperties(utilisateur, utilisateurDTO);
        return utilisateurDTO;
    }

    public Utilisateur toUtilisateur(UtilisateurDTO utilisateurDTO){
        if (utilisateurDTO==null){
            return null;
        }
        Utilisateur utilisateur = new Utilisateur();
        BeanUtils.copyProperties(utilisateurDTO, utilisateur);
        return utilisateur;
    }
}
