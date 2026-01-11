package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.AuditLogDTO;
import com.jco.bankbackend.entity.AuditLog;
import com.jco.bankbackend.mapping.AuditLogMapping;
import com.jco.bankbackend.repository.AuditLogRepository;
import com.jco.bankbackend.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditLogServiceImpl implements AuditLogService {
    AuditLogRepository auditLogRepository;
    AuditLogMapping auditLogMapping;
    @Autowired
    public AuditLogServiceImpl(AuditLogRepository auditLogRepository, AuditLogMapping auditLogMapping){
        this.auditLogRepository = auditLogRepository;
        this.auditLogMapping = auditLogMapping;
    }

    @Override
    public List<AuditLogDTO> findAll() {
        List<AuditLog> auditLogs = auditLogRepository.findAll();
        return auditLogs.stream().map(a->auditLogMapping.toAuditLogDTO(a)).collect(Collectors.toList());
    }

    @Override
    public AuditLogDTO findById(Long idAuditLog) {
        AuditLog auditLog = auditLogRepository.findById(idAuditLog).orElse(null);
        return auditLogMapping.toAuditLogDTO(auditLog);
    }

    @Override
    public AuditLogDTO save(AuditLog auditLog) {
        AuditLog auditLog1 = auditLogRepository.save(auditLog);
        return auditLogMapping.toAuditLogDTO(auditLog1);
    }

    @Override
    public AuditLogDTO update(AuditLog auditLog) {
        AuditLog auditLog1 = auditLogRepository.save(auditLog);
        return auditLogMapping.toAuditLogDTO(auditLog1);
    }

    @Override
    public AuditLogDTO delete(AuditLog auditLog) {
        auditLogRepository.delete(auditLog);
        return auditLogMapping.toAuditLogDTO(auditLog);
    }

    @Override
    public AuditLogDTO deleteById(Long idAuditLong) {
        AuditLog auditLog = auditLogRepository.findById(idAuditLong).orElse(null);
        auditLogRepository.deleteById(idAuditLong);
        return auditLogMapping.toAuditLogDTO(auditLog);
    }
}
