package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.ReleveDTO;
import com.jco.bankbackend.entity.Releve;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class ReleveMapping {
    public ReleveDTO toReleveDTO(Releve releve){
        if (releve==null){
            return null;
        }
        ReleveDTO releveDTO = new ReleveDTO();
        BeanUtils.copyProperties(releve, releveDTO);
        return releveDTO;
    }
    public Releve toReleve(ReleveDTO releveDTO){
        if (releveDTO==null){
            return null;
        }
        Releve releve = new Releve();
        BeanUtils.copyProperties(releveDTO, releve);
        return releve;
    }
}
