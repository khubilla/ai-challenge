package com.nextrack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String body;

    @Column(nullable = false)
    private Long authorId;

    private String authorName;

    @Column(nullable = false)
    private String issueKey;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Comment() {}

    public Comment(String body, Long authorId, String authorName, String issueKey) {
        this.body = body;
        this.authorId = authorId;
        this.authorName = authorName;
        this.issueKey = issueKey;
    }

    public Long getId() { return id; }
    public String getBody() { return body; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public String getIssueKey() { return issueKey; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
