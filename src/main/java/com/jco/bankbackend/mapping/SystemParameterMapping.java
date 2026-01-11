package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.SystemParameterDTO;
import com.jco.bankbackend.entity.SystemParameter;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class SystemParameterMapping {
    public SystemParameterDTO toSystemParameterDTO(SystemParameter systemParameter){
        if (systemParameter==null){
            return null;
        }
        SystemParameterDTO systemParameterDTO = new SystemParameterDTO();
        BeanUtils.copyProperties(systemParameter, systemParameterDTO);
        return systemParameterDTO;
    }
    public SystemParameter toSystemParameter(SystemParameterDTO systemParameterDTO){
        if (systemParameterDTO==null){
            return null;
        }
        SystemParameter systemParameter = new SystemParameter();
        BeanUtils.copyProperties(systemParameterDTO, systemParameter);
        return systemParameter;
    }
}
