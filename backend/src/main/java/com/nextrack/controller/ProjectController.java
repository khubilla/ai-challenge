package com.nextrack.controller;

import com.nextrack.dto.ProjectRequest;
import com.nextrack.entity.Project;
import com.nextrack.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:3000")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{key}")
    public Project getProject(@PathVariable String key) {
        return projectService.getProject(key);
    }

    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody ProjectRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(req));
    }

    @PutMapping("/{key}")
    public Project updateProject(@PathVariable String key, @Valid @RequestBody ProjectRequest req) {
        return projectService.updateProject(key, req);
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<Void> deleteProject(@PathVariable String key) {
        projectService.deleteProject(key);
        return ResponseEntity.noContent().build();
    }
}
