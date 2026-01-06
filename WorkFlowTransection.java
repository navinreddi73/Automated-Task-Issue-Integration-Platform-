package com.dev.project.dev.project;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="workFlow_Transection")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder


public class WorkFlowTransection {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromStatus;
    private String toStatus;
    private String actionName;
    private String allowedRole;
    private Role role;


    @ManyToOne
    @JoinColumn(name="workFlow_id")
    private WorkFlow workFlow;
}
