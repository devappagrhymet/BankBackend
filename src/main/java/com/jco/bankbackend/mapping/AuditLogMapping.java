package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.AuditLogDTO;
import com.jco.bankbackend.entity.AuditLog;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class AuditLogMapping {
    public AuditLogDTO toAuditLogDTO(AuditLog auditLog){
        if (auditLog==null){
            return null;
        }
        AuditLogDTO auditLogDTO = new AuditLogDTO();
        BeanUtils.copyProperties(auditLog, auditLogDTO);
        return auditLogDTO;
    }

    public AuditLog toAuditLog(AuditLogDTO auditLogDTO){
        if (auditLogDTO==null){
            return null;
        }
        AuditLog auditLog = new AuditLog();
        BeanUtils.copyProperties(auditLogDTO, auditLog);
        return auditLog;
    }

}
