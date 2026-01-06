package com.dev.project.dev.project;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserProfileDTO {

    private String userName;
    private String userOrganizationEmail;
    private String department;
    private String designation;
    private String organizationName;
    private LocalDateTime createdAt;
    private
}
