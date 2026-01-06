package com.dev.project.dev.project;


import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;


import java.util.List;
import java.util.Optional;

@Repository

public interface IssueRepository  extends JpaRepository<Issue,Long> {

    Optional<Issue>findByIssueKey(String issueKey);
    List<Issue>findByAssignedEmail(String assignedEmail);
    List<Issue>findBySprintId(Long sprintId);
    List<Issue>findByEpcId(Long epicId);
    List<Issue>findByIssueStatus(String status);

}

