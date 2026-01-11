package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.SystemParameterDTO;
import com.jco.bankbackend.entity.SystemParameter;

import java.util.List;

public interface SystemParameterService {
    public List<SystemParameterDTO> findAll();
    public SystemParameterDTO findById(Long idSystemParameter);
    public SystemParameterDTO save(SystemParameter systemParameter);
    public SystemParameterDTO update(SystemParameter systemParameter);
    public SystemParameterDTO delete(SystemParameter systemParameter);
    public SystemParameterDTO deleteById(Long idSystemParameter);
}
