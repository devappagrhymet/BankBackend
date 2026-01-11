package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.ReleveDTO;
import com.jco.bankbackend.entity.Releve;

import java.util.List;

public interface ReleveService {
    public List<ReleveDTO> findAll();
    public ReleveDTO findById(Long idReleve);
    public ReleveDTO save(Releve releve);
    public ReleveDTO update(Releve releve);
    public ReleveDTO delete(Releve releve);

    public ReleveDTO deleteById(Long idReleve);
}
