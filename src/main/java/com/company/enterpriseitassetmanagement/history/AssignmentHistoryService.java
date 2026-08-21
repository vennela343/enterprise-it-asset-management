package com.company.enterpriseitassetmanagement.history;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentHistoryService {

    @Autowired
    private AssignmentHistoryRepository historyRepository;

    public AssignmentHistory saveHistory(AssignmentHistory history) {
        return historyRepository.save(history);
    }

    public List<AssignmentHistory> getAllHistory() {
        return historyRepository.findAll();
    }
}