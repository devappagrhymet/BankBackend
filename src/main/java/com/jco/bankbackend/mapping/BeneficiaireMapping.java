package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.BeneficiaireDTO;
import com.jco.bankbackend.entity.Beneficiaire;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaireMapping {
    public BeneficiaireDTO toBeneficiaireDTO(Beneficiaire beneficiaire){
        if (beneficiaire==null){
            return null;
        }
        BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
        BeanUtils.copyProperties(beneficiaire, beneficiaireDTO);
        return beneficiaireDTO;
    }
    public Beneficiaire toBeneficiaire(BeneficiaireDTO beneficiaireDTO){
        if (beneficiaireDTO==null){
            return null;
        }
        Beneficiaire beneficiaire = new Beneficiaire();
        BeanUtils.copyProperties(beneficiaireDTO, beneficiaire);
        return beneficiaire;
    }
}
