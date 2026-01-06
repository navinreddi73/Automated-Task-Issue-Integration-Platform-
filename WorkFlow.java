package com.dev.project.dev.project;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table("workFlow")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class WorkFlow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "workFlow",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkFlowTransection> transections ;


}
