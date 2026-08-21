package com.company.enterpriseitassetmanagement.history;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AssignmentHistoryRepository
        extends JpaRepository<AssignmentHistory, Long> {
}