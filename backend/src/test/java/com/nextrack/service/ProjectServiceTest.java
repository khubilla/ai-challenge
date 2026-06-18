package com.nextrack.service;

import com.nextrack.dto.ProjectRequest;
import com.nextrack.entity.Project;
import com.nextrack.repository.ProjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService;

    private Project sampleProject;

    @BeforeEach
    void setUp() {
        sampleProject = new Project("NEX", "NexTrack", "Tracking system");
    }

    @Test
    void getAllProjects_returnsAllProjects() {
        when(projectRepository.findAll()).thenReturn(List.of(sampleProject));
        List<Project> result = projectService.getAllProjects();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getKey()).isEqualTo("NEX");
    }

    @Test
    void getProject_whenExists_returnsProject() {
        when(projectRepository.findById("NEX")).thenReturn(Optional.of(sampleProject));
        Project result = projectService.getProject("NEX");
        assertThat(result.getName()).isEqualTo("NexTrack");
    }

    @Test
    void getProject_whenNotFound_throwsException() {
        when(projectRepository.findById("XXX")).thenReturn(Optional.empty());
        assertThatThrownBy(() -> projectService.getProject("XXX"))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Project not found");
    }

    @Test
    void createProject_withUniqueKey_savesAndReturns() {
        when(projectRepository.existsByKeyIgnoreCase("NEX")).thenReturn(false);
        when(projectRepository.save(any())).thenReturn(sampleProject);
        ProjectRequest req = new ProjectRequest("NEX", "NexTrack", "desc");
        Project result = projectService.createProject(req);
        assertThat(result.getKey()).isEqualTo("NEX");
        verify(projectRepository).save(any(Project.class));
    }

    @Test
    void createProject_withDuplicateKey_throwsException() {
        when(projectRepository.existsByKeyIgnoreCase("NEX")).thenReturn(true);
        ProjectRequest req = new ProjectRequest("NEX", "NexTrack", "desc");
        assertThatThrownBy(() -> projectService.createProject(req))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("already exists");
    }

    @Test
    void deleteProject_whenExists_deletesSuccessfully() {
        when(projectRepository.existsById("NEX")).thenReturn(true);
        projectService.deleteProject("NEX");
        verify(projectRepository).deleteById("NEX");
    }

    @Test
    void deleteProject_whenNotFound_throwsException() {
        when(projectRepository.existsById("XXX")).thenReturn(false);
        assertThatThrownBy(() -> projectService.deleteProject("XXX"))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Project not found");
    }
}
