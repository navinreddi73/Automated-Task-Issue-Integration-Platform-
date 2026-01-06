package com.dev.project.dev.project;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="issueComments")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class IssueComments {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long issueId;
    private String authorEmail;


    @Column(length = 2000)
    private String body;

    private LocalDateTime createdAt=LocalDateTime.now();




}





