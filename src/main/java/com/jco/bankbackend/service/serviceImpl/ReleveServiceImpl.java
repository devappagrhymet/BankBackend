package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.ReleveDTO;
import com.jco.bankbackend.entity.Releve;
import com.jco.bankbackend.mapping.ReleveMapping;
import com.jco.bankbackend.repository.ReleveRepository;
import com.jco.bankbackend.service.ReleveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReleveServiceImpl implements ReleveService {
    ReleveRepository releveRepository;
    ReleveMapping releveMapping;
    @Autowired
    public ReleveServiceImpl(ReleveRepository releveRepository, ReleveMapping releveMapping){
        this.releveRepository = releveRepository;
        this.releveMapping = releveMapping;
    }

    @Override
    public List<ReleveDTO> findAll() {
        List<Releve> releves = releveRepository.findAll();
        return releves.stream().map(r->releveMapping.toReleveDTO(r)).collect(Collectors.toList());
    }

    @Override
    public ReleveDTO findById(Long idReleve) {
        Releve releve = releveRepository.findById(idReleve).orElse(null);
        return releveMapping.toReleveDTO(releve);
    }

    @Override
    public ReleveDTO save(Releve releve) {
        Releve releve1 = releveRepository.save(releve);
        return releveMapping.toReleveDTO(releve1);
    }

    @Override
    public ReleveDTO update(Releve releve) {
        Releve releve1 = releveRepository.save(releve);
        return releveMapping.toReleveDTO(releve1);
    }

    @Override
    public ReleveDTO delete(Releve releve) {
        releveRepository.delete(releve);
        return releveMapping.toReleveDTO(releve);
    }

    @Override
    public ReleveDTO deleteById(Long idReleve) {
        Releve releve = releveRepository.findById(idReleve).orElse(null);
        releveRepository.deleteById(idReleve);
        return releveMapping.toReleveDTO(releve);
    }


}
