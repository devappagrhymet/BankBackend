package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.ReleveDTO;
import com.jco.bankbackend.entity.Releve;
import com.jco.bankbackend.service.serviceImpl.ReleveServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/releve")
@CrossOrigin("*")
public class ReleveController {
    ReleveServiceImpl releveServiceImpl;
    @Autowired
    public ReleveController(ReleveServiceImpl releveServiceImpl){
        this.releveServiceImpl = releveServiceImpl;
    }

    @GetMapping("/all")
    public List<ReleveDTO> getAll(){
        return releveServiceImpl.findAll();
    }

    @PostMapping("/save")
    public ReleveDTO save(@RequestBody Releve releve){
        return releveServiceImpl.save(releve);
    }

    @PostMapping("/update")
    public ReleveDTO update(@RequestBody Releve releve){
        return releveServiceImpl.update(releve);
    }

    @PostMapping("/delete")
    public ReleveDTO delete(@RequestBody Releve releve){
        return releveServiceImpl.delete(releve);
    }

    @GetMapping("/delete/{idReleve}")
    public ReleveDTO deleteById(@PathVariable Long idReleve){
        return releveServiceImpl.deleteById(idReleve);
    }

    @GetMapping("/find/{idReleve}")
    public ReleveDTO findById(@PathVariable Long idReleve){
        return releveServiceImpl.findById(idReleve);
    }
}
