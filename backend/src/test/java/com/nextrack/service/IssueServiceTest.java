package com.nextrack.service;

import com.nextrack.dto.IssueRequest;
import com.nextrack.dto.StatusUpdateRequest;
import com.nextrack.entity.Issue;
import com.nextrack.entity.Project;
import com.nextrack.enums.IssueStatus;
import com.nextrack.enums.IssueType;
import com.nextrack.repository.IssueRepository;
import com.nextrack.repository.UserRepository;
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
class IssueServiceTest {

    @Mock private IssueRepository issueRepository;
    @Mock private ProjectService projectService;
    @Mock private UserRepository userRepository;

    @InjectMocks
    private IssueService issueService;

    private Project project;
    private Issue issue;

    @BeforeEach
    void setUp() {
        project = new Project("NEX", "NexTrack", "desc");
        issue = new Issue("NEX-1", "Fix bug", "details", IssueType.BUG, "NEX");
    }

    @Test
    void getIssuesForProject_returnsIssues() {
        when(issueRepository.findByProjectKey("NEX")).thenReturn(List.of(issue));
        List<Issue> result = issueService.getIssuesForProject("NEX");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getIssueKey()).isEqualTo("NEX-1");
    }

    @Test
    void createIssue_generatesKeyAndSaves() {
        when(projectService.getProject("NEX")).thenReturn(project);
        when(issueRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        when(projectService.saveProject(any())).thenReturn(project);

        IssueRequest req = new IssueRequest("Fix bug", "details", IssueType.BUG, null);
        Issue result = issueService.createIssue("NEX", req);

        assertThat(result.getIssueKey()).isEqualTo("NEX-1");
        assertThat(result.getStatus()).isEqualTo(IssueStatus.TO_DO);
    }

    @Test
    void createIssue_withNonExistentAssignee_throwsException() {
        when(projectService.getProject("NEX")).thenReturn(project);
        when(userRepository.existsById(99L)).thenReturn(false);

        IssueRequest req = new IssueRequest("Fix bug", "details", IssueType.BUG, 99L);
        assertThatThrownBy(() -> issueService.createIssue("NEX", req))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("User not found");
    }

    @Test
    void updateStatus_changesIssueStatus() {
        when(issueRepository.findById("NEX-1")).thenReturn(Optional.of(issue));
        when(issueRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Issue result = issueService.updateStatus("NEX-1", new StatusUpdateRequest(IssueStatus.IN_PROGRESS));
        assertThat(result.getStatus()).isEqualTo(IssueStatus.IN_PROGRESS);
    }

    @Test
    void getIssue_whenNotFound_throwsException() {
        when(issueRepository.findById("NEX-99")).thenReturn(Optional.empty());
        assertThatThrownBy(() -> issueService.getIssue("NEX-99"))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Issue not found");
    }
}
