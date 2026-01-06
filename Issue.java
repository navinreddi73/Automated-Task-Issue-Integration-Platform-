package com.dev.project.dev.project;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="issue")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true,nullable = false)
    private String issueKey;

    @Column(nullable = false)
    private String issueTitle;

    @Column(length = 2000)
    private String issueDescription;

    @Enumerated(EnumType.STRING)
    private IssueType issueType;

    @Enumerated(EnumType.STRING)
    private  IssuePriority issuePriority;

    @Enumerated(EnumType.STRING)
    private IssueStatus issueStatus;


    private String assignedEmail;
    private String reporterEmail;

    private Long epicId;
    private Long sprintId;

    private LocalDateTime createdAt=LocalDateTime.now();
    private LocalDateTime updatedAt=LocalDateTime.now();
    private LocalDateTime dueDate;




    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "issue_lable",
                       joinColumns = @JoinColumn(name="issue_id"),
                        inverseJoinColumns = @JoinColumn(name="lable_id"))

    private Set<Lable> lables=new HashSet<>();

    @ManyToOne
    @JoinColumn(name="target_issue_id",nullable = false)
    private Issue targetIssueId;



    public enum IssuePriority {
        LOW, MEDIUM, HIGH,CRITICAL


    }
    public enum IssueStatus {
        OPEN, TODO, INPROGRESS, INREVIEW, DONE, CLOSED, REOPEN, BLOCK
    }
}

