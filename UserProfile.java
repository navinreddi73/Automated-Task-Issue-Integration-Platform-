package com.dev.project.dev.project;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="userprofile")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String userOrganizationEmail;

    private String department;
    private String designation;
    private String Organization;
    private LocalDateTime createdAt=LocalDateTime.now();
    private boolean active=true;
}
