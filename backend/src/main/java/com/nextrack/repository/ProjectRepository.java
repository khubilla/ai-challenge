package com.nextrack.repository;

import com.nextrack.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, String> {
    boolean existsByKeyIgnoreCase(String key);
}
