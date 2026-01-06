package com.dev.project.dev.project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmailLogRepositry extends JpaRepository<EmailLog, Long> {

}

