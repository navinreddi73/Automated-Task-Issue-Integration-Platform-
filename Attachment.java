package com.dev.project.dev.project;


import jakarta.persistence.*;

@Entity
@Table(name="attachment")
public class Attachment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Long issueId;
    private String fileName;
    private String contentType;
    private Long storagePath;
    private String uploadedBy;


    public void setIssueId(Long issueId) {

    }
}
