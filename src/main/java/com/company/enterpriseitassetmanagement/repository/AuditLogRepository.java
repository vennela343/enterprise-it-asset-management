package com.company.enterpriseitassetmanagement.repository;

import com.company.enterpriseitassetmanagement.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}