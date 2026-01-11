package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.CompteBancaireDTO;
import com.jco.bankbackend.entity.CompteBancaire;
import com.jco.bankbackend.mapping.CompteBancaireMapping;
import com.jco.bankbackend.repository.CompteBancaireRepository;
import com.jco.bankbackend.service.CompteBancaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompteBancaireServiceImpl implements CompteBancaireService {
    CompteBancaireRepository compteBancaireRepository;
    CompteBancaireMapping compteBancaireMapping;
    @Autowired
    public CompteBancaireServiceImpl(CompteBancaireRepository compteBancaireRepository, CompteBancaireMapping compteBancaireMapping){
        this.compteBancaireRepository = compteBancaireRepository;
        this.compteBancaireMapping = compteBancaireMapping;
    }

    @Override
    public List<CompteBancaireDTO> findAll(){
        List<CompteBancaire> ComptesBancaires = compteBancaireRepository.findAll();
        return ComptesBancaires.stream().map(c->compteBancaireMapping.toCompteBancaireDTO(c)).collect(Collectors.toList());
    }

    @Override
    public CompteBancaireDTO findById(Long idCompteBancaire){
        CompteBancaire compteBancaire = compteBancaireRepository.findById(idCompteBancaire).orElse(null);
        return compteBancaireMapping.toCompteBancaireDTO(compteBancaire);
    }

    @Override
    public CompteBancaireDTO save(CompteBancaire compteBancaire){
        CompteBancaire compteBancaire1 = compteBancaireRepository.save(compteBancaire);
        return compteBancaireMapping.toCompteBancaireDTO(compteBancaire1);
    }

    @Override
    public CompteBancaireDTO update(CompteBancaire compteBancaire){
        CompteBancaire compteBancaire1 = compteBancaireRepository.save(compteBancaire);
        return compteBancaireMapping.toCompteBancaireDTO(compteBancaire1);
    }

    @Override
    public CompteBancaireDTO delete(CompteBancaire compteBancaire){
        compteBancaireRepository.delete(compteBancaire);
        return compteBancaireMapping.toCompteBancaireDTO(compteBancaire);
    }

    @Override
    public CompteBancaireDTO deleteById(Long idCompteBancaire) {
        CompteBancaire compteBancaire = compteBancaireRepository.findById(idCompteBancaire).orElse(null);
        compteBancaireRepository.deleteById(idCompteBancaire);
        return compteBancaireMapping.toCompteBancaireDTO(compteBancaire);
    }

}
