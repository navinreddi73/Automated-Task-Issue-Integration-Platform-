package com.dev.project.dev.project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;


public interface IssueCommentRepositry extends JpaRepository<IssueComments,Long> {

    @Override
    List<IssueComments> findByIssueId(Long issueId);
}
