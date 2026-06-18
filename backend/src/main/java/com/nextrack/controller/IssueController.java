package com.nextrack.controller;

import com.nextrack.dto.IssueRequest;
import com.nextrack.dto.StatusUpdateRequest;
import com.nextrack.entity.Issue;
import com.nextrack.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectKey}/issues")
@CrossOrigin(origins = "http://localhost:3000")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping
    public List<Issue> getIssues(@PathVariable String projectKey) {
        return issueService.getIssuesForProject(projectKey);
    }

    @GetMapping("/{issueKey}")
    public Issue getIssue(@PathVariable String projectKey, @PathVariable String issueKey) {
        return issueService.getIssue(issueKey);
    }

    @PostMapping
    public ResponseEntity<Issue> createIssue(@PathVariable String projectKey,
                                              @Valid @RequestBody IssueRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(issueService.createIssue(projectKey, req));
    }

    @PutMapping("/{issueKey}")
    public Issue updateIssue(@PathVariable String projectKey,
                              @PathVariable String issueKey,
                              @Valid @RequestBody IssueRequest req) {
        return issueService.updateIssue(issueKey, req);
    }

    @PatchMapping("/{issueKey}/status")
    public Issue updateStatus(@PathVariable String projectKey,
                               @PathVariable String issueKey,
                               @Valid @RequestBody StatusUpdateRequest req) {
        return issueService.updateStatus(issueKey, req);
    }

    @DeleteMapping("/{issueKey}")
    public ResponseEntity<Void> deleteIssue(@PathVariable String projectKey,
                                             @PathVariable String issueKey) {
        issueService.deleteIssue(issueKey);
        return ResponseEntity.noContent().build();
    }
}
