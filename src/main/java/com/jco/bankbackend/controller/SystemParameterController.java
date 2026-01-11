package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.SystemParameterDTO;
import com.jco.bankbackend.entity.SystemParameter;
import com.jco.bankbackend.service.serviceImpl.SystemParameterServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/system_parameter")
@CrossOrigin("*")
public class SystemParameterController {
    SystemParameterServiceImpl systemParameterServiceImpl;
    @Autowired
    public SystemParameterController(SystemParameterServiceImpl systemParameterServiceImpl){
        this.systemParameterServiceImpl = systemParameterServiceImpl;
    }

    @GetMapping("/all")
    public List<SystemParameterDTO> getAll(){
        return systemParameterServiceImpl.findAll();
    }

    @PostMapping("/save")
    public SystemParameterDTO save(@RequestBody SystemParameter systemParameter){
        return systemParameterServiceImpl.save(systemParameter);
    }

    @PostMapping("/update")
    public SystemParameterDTO update(@RequestBody SystemParameter systemParameter){
        return systemParameterServiceImpl.update(systemParameter);
    }

    @PostMapping("/delete")
    public SystemParameterDTO delete(@RequestBody SystemParameter systemParameter){
        return systemParameterServiceImpl.delete(systemParameter);
    }

    @GetMapping("/delete/{idSystemParameter}")
    public SystemParameterDTO deleteById(@PathVariable Long idSystemParameter){
        return systemParameterServiceImpl.deleteById(idSystemParameter);
    }

    @GetMapping("/find/{idSystemParameter}")
    public SystemParameterDTO findById(@PathVariable Long idSystemParameter){
        return systemParameterServiceImpl.findById(idSystemParameter);
    }

}
