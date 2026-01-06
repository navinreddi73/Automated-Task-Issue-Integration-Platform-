package com.dev.project.dev.project;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LableRepositry extends JpaRepository<Lable,Long> {
    <T> Optional<T> findByLableName(String lableName);
}
