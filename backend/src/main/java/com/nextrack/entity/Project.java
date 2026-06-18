package com.nextrack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @Column(name = "project_key", nullable = false, unique = true, length = 6)
    private String key;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private int issueCounter = 0;

    protected Project() {}

    public Project(String key, String name, String description) {
        this.key = key.toUpperCase();
        this.name = name;
        this.description = description;
    }

    public String getKey() { return key; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public int getIssueCounter() { return issueCounter; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public int incrementAndGetCounter() { return ++issueCounter; }
}
