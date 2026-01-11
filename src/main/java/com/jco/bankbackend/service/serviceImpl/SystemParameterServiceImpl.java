package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.SystemParameterDTO;
import com.jco.bankbackend.entity.SystemParameter;
import com.jco.bankbackend.mapping.SystemParameterMapping;
import com.jco.bankbackend.repository.SystemParameterRepository;
import com.jco.bankbackend.service.SystemParameterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SystemParameterServiceImpl implements SystemParameterService {
    SystemParameterRepository systemParameterRepository;
    SystemParameterMapping systemParameterMapping;
    @Autowired
    public SystemParameterServiceImpl(SystemParameterRepository systemParameterRepository, SystemParameterMapping systemParameterMapping){
        this.systemParameterRepository=systemParameterRepository;
        this.systemParameterMapping = systemParameterMapping;
    }

    @Override
    public List<SystemParameterDTO> findAll() {
        List<SystemParameter> systemParameters = systemParameterRepository.findAll();
        return systemParameters.stream().map(s->systemParameterMapping.toSystemParameterDTO(s)).collect(Collectors.toList());
    }

    @Override
    public SystemParameterDTO findById(Long idSystemParameter) {
        SystemParameter systemParameter = systemParameterRepository.findById(idSystemParameter).orElse(null);
        return systemParameterMapping.toSystemParameterDTO(systemParameter);
    }

    @Override
    public SystemParameterDTO save(SystemParameter systemParameter) {
        SystemParameter systemParameter1 = systemParameterRepository.save(systemParameter);
        return systemParameterMapping.toSystemParameterDTO(systemParameter1);
    }

    @Override
    public SystemParameterDTO update(SystemParameter systemParameter) {
        SystemParameter systemParameter1 = systemParameterRepository.save(systemParameter);
        return systemParameterMapping.toSystemParameterDTO(systemParameter1);
    }

    @Override
    public SystemParameterDTO delete(SystemParameter systemParameter) {
        systemParameterRepository.delete(systemParameter);
        return systemParameterMapping.toSystemParameterDTO(systemParameter);
    }

    @Override
    public SystemParameterDTO deleteById(Long idSystemParameter) {
        SystemParameter systemParameter = systemParameterRepository.findById(idSystemParameter).orElse(null);
        systemParameterRepository.deleteById(idSystemParameter);
        return systemParameterMapping.toSystemParameterDTO(systemParameter);
    }

}
