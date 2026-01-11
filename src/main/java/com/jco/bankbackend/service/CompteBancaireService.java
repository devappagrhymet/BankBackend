package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.CompteBancaireDTO;
import com.jco.bankbackend.entity.CompteBancaire;

import java.util.List;

public interface CompteBancaireService {
    public List<CompteBancaireDTO> findAll();
    public CompteBancaireDTO findById(Long idCompteBancaire);
    public CompteBancaireDTO save(CompteBancaire compteBancaire);
    public CompteBancaireDTO update(CompteBancaire compteBancaire);
    public CompteBancaireDTO delete(CompteBancaire compteBancaire);

    public CompteBancaireDTO deleteById(Long idCompteBancaire);
}
