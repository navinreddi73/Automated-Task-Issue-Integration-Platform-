package com.dev.project.dev.project;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public  interface WorkFlowRepositry  extends JpaRepository<WorkFlowTransection,Long> {

    Optional<WorkFlow> findByName(String name);


}
