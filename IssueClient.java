package com.dev.project.dev.project;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "issue-service", url = "http://localhost:8080/api/issues")
public interface IssueClient {

    // ---------------------- UPDATE STATUS ----------------------
    @PutMapping("/{issueId}/status")
    void updateStatus(
            @PathVariable Long issueId,
            @RequestParam IssueStatus status,
            @RequestParam String updatedBy
    );

    // ---------------------- ADD COMMIT / COMMENT ----------------------
    @PostMapping("/{issueId}/comments")
    void addCommit(
            @PathVariable Long issueId,
            @RequestParam String author,
            @RequestParam String message
    );

    // ---------------------- CLOSE ISSUE ----------------------
    @PutMapping("/{issueId}/close")
    void closeIssue(
            @PathVariable Long issueId,
            @RequestParam String closedBy
    );
}
