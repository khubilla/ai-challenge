package com.nextrack.service;

import com.nextrack.dto.ProjectRequest;
import com.nextrack.entity.Project;
import com.nextrack.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProject(String key) {
        return projectRepository.findById(key.toUpperCase())
            .orElseThrow(() -> new RuntimeException("Project not found: " + key));
    }

    public Project createProject(ProjectRequest req) {
        if (projectRepository.existsByKeyIgnoreCase(req.key())) {
            throw new RuntimeException("Project with key '" + req.key() + "' already exists");
        }
        return projectRepository.save(new Project(req.key(), req.name(), req.description()));
    }

    public Project updateProject(String key, ProjectRequest req) {
        Project project = getProject(key);
        project.setName(req.name());
        project.setDescription(req.description());
        return projectRepository.save(project);
    }

    public void deleteProject(String key) {
        if (!projectRepository.existsById(key.toUpperCase())) {
            throw new RuntimeException("Project not found: " + key);
        }
        projectRepository.deleteById(key.toUpperCase());
    }

    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }
}
