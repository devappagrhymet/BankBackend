package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.AuditLogDTO;
import com.jco.bankbackend.entity.AuditLog;
import com.jco.bankbackend.service.serviceImpl.AuditLogServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit_log")
@CrossOrigin("*")
public class AuditLogController {
    AuditLogServiceImpl auditLogServiceImpl;
    @Autowired
    public AuditLogController(AuditLogServiceImpl auditLogServiceImpl){
        this.auditLogServiceImpl = auditLogServiceImpl;
    }

    @GetMapping("/all")
    public List<AuditLogDTO> getAll(){
        return auditLogServiceImpl.findAll();
    }

    @PostMapping("/save")
    public AuditLogDTO save(@RequestBody AuditLog auditLog){
        return auditLogServiceImpl.save(auditLog);
    }

    @PostMapping("/update")
    public AuditLogDTO update(@RequestBody AuditLog auditLog){
        return auditLogServiceImpl.update(auditLog);
    }

    @PostMapping("/delete")
    public AuditLogDTO delete(@RequestBody AuditLog auditLog){
        return auditLogServiceImpl.delete(auditLog);
    }

    @GetMapping("/delete/{idAuditLong}")
    public AuditLogDTO deleteById(@PathVariable Long idAuditLong){
        return auditLogServiceImpl.deleteById(idAuditLong);
    }

    @GetMapping("/find/{idAuditLong}")
    public AuditLogDTO findById(@PathVariable Long idAuditLong){
        return auditLogServiceImpl.findById(idAuditLong);
    }

}
