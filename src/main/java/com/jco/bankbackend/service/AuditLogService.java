package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.AuditLogDTO;
import com.jco.bankbackend.entity.AuditLog;

import java.util.List;

public interface AuditLogService {
    public List<AuditLogDTO> findAll();
    public AuditLogDTO findById(Long idAuditLog);
    public AuditLogDTO save(AuditLog auditLog);
    public AuditLogDTO update(AuditLog auditLog);
    public AuditLogDTO delete(AuditLog auditLog);

    public AuditLogDTO deleteById(Long idAuditLong);
}
