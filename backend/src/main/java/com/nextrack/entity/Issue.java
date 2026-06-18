package com.nextrack.entity;

import com.nextrack.enums.IssueStatus;
import com.nextrack.enums.IssueType;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "issues")
public class Issue {

    @Id
    @Column(nullable = false, unique = true)
    private String issueKey;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueStatus status = IssueStatus.TO_DO;

    @Column(nullable = false)
    private String projectKey;

    private Long assigneeId;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Issue() {}

    public Issue(String issueKey, String title, String description, IssueType type, String projectKey) {
        this.issueKey = issueKey;
        this.title = title;
        this.description = description;
        this.type = type;
        this.projectKey = projectKey;
    }

    public String getIssueKey() { return issueKey; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public IssueType getType() { return type; }
    public IssueStatus getStatus() { return status; }
    public String getProjectKey() { return projectKey; }
    public Long getAssigneeId() { return assigneeId; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setType(IssueType type) { this.type = type; }
    public void setStatus(IssueStatus status) { this.status = status; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }
}
