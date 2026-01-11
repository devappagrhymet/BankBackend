package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.BeneficiaireDTO;
import com.jco.bankbackend.entity.Beneficiaire;
import com.jco.bankbackend.mapping.BeneficiaireMapping;
import com.jco.bankbackend.repository.BeneficiaireRepository;
import com.jco.bankbackend.service.BeneficiaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BeneficiaireServiceImpl implements BeneficiaireService {
    BeneficiaireRepository beneficiaireRepository;
    BeneficiaireMapping beneficiaireMapping;
    @Autowired
    public BeneficiaireServiceImpl(BeneficiaireRepository beneficiaireRepository, BeneficiaireMapping beneficiaireMapping){
        this.beneficiaireRepository = beneficiaireRepository;
        this.beneficiaireMapping = beneficiaireMapping;
    }

    @Override
    public List<BeneficiaireDTO> findAll(){
        List<Beneficiaire> beneficiaires = beneficiaireRepository.findAll();
        return beneficiaires.stream().map(b->beneficiaireMapping.toBeneficiaireDTO(b)).collect(Collectors.toList());
    }

    @Override
    public BeneficiaireDTO findById(Long idBeneficiaire){
        Beneficiaire beneficiaire = beneficiaireRepository.findById(idBeneficiaire).orElse(null);
        return beneficiaireMapping.toBeneficiaireDTO(beneficiaire);
    }

    @Override
    public BeneficiaireDTO save(Beneficiaire beneficiaire){
        Beneficiaire beneficiaire1= beneficiaireRepository.save(beneficiaire);
        return beneficiaireMapping.toBeneficiaireDTO(beneficiaire1);
    }

    @Override
    public BeneficiaireDTO update(Beneficiaire beneficiaire){
        Beneficiaire beneficiaire1= beneficiaireRepository.save(beneficiaire);
        return beneficiaireMapping.toBeneficiaireDTO(beneficiaire1);
    }

    @Override
    public BeneficiaireDTO delete(Beneficiaire beneficiaire){
        beneficiaireRepository.delete(beneficiaire);
        return beneficiaireMapping.toBeneficiaireDTO(beneficiaire);
    }

    @Override
    public BeneficiaireDTO deleteById(Long idBeneficiaire) {
        Beneficiaire beneficiaire = beneficiaireRepository.findById(idBeneficiaire).orElse(null);
        beneficiaireRepository.deleteById(idBeneficiaire);
        return beneficiaireMapping.toBeneficiaireDTO(beneficiaire);
    }

}
