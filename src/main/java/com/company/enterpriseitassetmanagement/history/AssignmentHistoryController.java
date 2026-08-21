package com.company.enterpriseitassetmanagement.history;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
public class AssignmentHistoryController {

    @Autowired
    private AssignmentHistoryService historyService;

    @GetMapping
    public List<AssignmentHistory> getHistory() {
        return historyService.getAllHistory();
    }
}
