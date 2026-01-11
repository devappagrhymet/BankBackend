package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.CompteBancaireDTO;
import com.jco.bankbackend.entity.CompteBancaire;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CompteBancaireMapping {
    public CompteBancaireDTO toCompteBancaireDTO(CompteBancaire compteBancaire){
        if (compteBancaire==null){
            return null;
        }
        CompteBancaireDTO compteBancaireDTO = new CompteBancaireDTO();
        BeanUtils.copyProperties(compteBancaire, compteBancaireDTO);
        return compteBancaireDTO;
    }
    public CompteBancaire toCompteBancaire(CompteBancaireDTO compteBancaireDTO){
        CompteBancaire compteBancaire = new CompteBancaire();
        BeanUtils.copyProperties(compteBancaireDTO, compteBancaire);
        return compteBancaire;
    }
}
