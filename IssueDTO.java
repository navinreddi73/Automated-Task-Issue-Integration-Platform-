package com.dev.project.dev.project;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.dev.project.dev.project.Enum.IssuePriority;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor


public class IssueDTO {

    private String issueKey;
    private String issueTitle;
    private String issueDescription;
    private IssueType issueType;
    private IssuePriority issuePriority;
    private IssueStatus issueStatus;


    private String assignedEmail;
    private String reporterEmail;

    private Long epicId;
    private Long sprintId;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private LocalDateTime dueDate;
    private Set<String> lables;







}


