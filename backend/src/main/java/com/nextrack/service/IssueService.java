package com.nextrack.service;

import com.nextrack.dto.IssueRequest;
import com.nextrack.dto.StatusUpdateRequest;
import com.nextrack.entity.Issue;
import com.nextrack.entity.Project;
import com.nextrack.repository.IssueRepository;
import com.nextrack.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final ProjectService projectService;
    private final UserRepository userRepository;

    public IssueService(IssueRepository issueRepository,
                        ProjectService projectService,
                        UserRepository userRepository) {
        this.issueRepository = issueRepository;
        this.projectService = projectService;
        this.userRepository = userRepository;
    }

    public List<Issue> getIssuesForProject(String projectKey) {
        return issueRepository.findByProjectKey(projectKey.toUpperCase());
    }

    public Issue getIssue(String issueKey) {
        return issueRepository.findById(issueKey)
            .orElseThrow(() -> new RuntimeException("Issue not found: " + issueKey));
    }

    public void assertIssueExists(String issueKey) {
        if (!issueRepository.existsById(issueKey)) {
            throw new RuntimeException("Issue not found: " + issueKey);
        }
    }

    public Issue createIssue(String projectKey, IssueRequest req) {
        Project project = projectService.getProject(projectKey);

        if (req.assigneeId() != null && !userRepository.existsById(req.assigneeId())) {
            throw new RuntimeException("User not found: " + req.assigneeId());
        }

        int number = project.incrementAndGetCounter();
        projectService.saveProject(project);

        String issueKey = project.getKey() + "-" + number;
        Issue issue = new Issue(issueKey, req.title(), req.description(), req.type(), project.getKey());
        issue.setAssigneeId(req.assigneeId());
        return issueRepository.save(issue);
    }

    public Issue updateIssue(String issueKey, IssueRequest req) {
        Issue issue = getIssue(issueKey);
        if (req.assigneeId() != null && !userRepository.existsById(req.assigneeId())) {
            throw new RuntimeException("User not found: " + req.assigneeId());
        }
        issue.setTitle(req.title());
        issue.setDescription(req.description());
        issue.setType(req.type());
        issue.setAssigneeId(req.assigneeId());
        return issueRepository.save(issue);
    }

    public Issue updateStatus(String issueKey, StatusUpdateRequest req) {
        Issue issue = getIssue(issueKey);
        issue.setStatus(req.status());
        return issueRepository.save(issue);
    }

    public void deleteIssue(String issueKey) {
        if (!issueRepository.existsById(issueKey)) {
            throw new RuntimeException("Issue not found: " + issueKey);
        }
        issueRepository.deleteById(issueKey);
    }
}
