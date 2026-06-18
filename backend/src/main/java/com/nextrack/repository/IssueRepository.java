package com.nextrack.repository;

import com.nextrack.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, String> {
    List<Issue> findByProjectKey(String projectKey);
}
