package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.BeneficiaireDTO;
import com.jco.bankbackend.entity.Beneficiaire;

import java.util.List;

public interface BeneficiaireService {
    public List<BeneficiaireDTO> findAll();
    public BeneficiaireDTO findById(Long idBeneficiaire);
    public BeneficiaireDTO save(Beneficiaire beneficiaire);
    public BeneficiaireDTO update(Beneficiaire beneficiaire);
    public BeneficiaireDTO delete(Beneficiaire beneficiaire);

    public BeneficiaireDTO deleteById(Long idBeneficiaire);
}
