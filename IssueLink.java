package com.dev.project.dev.project;

import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="issueLink")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder


public class IssueLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private long sourceIssueId;
    private long targetIssueId;
    private String linkType;
    private Long issuelink;

}
