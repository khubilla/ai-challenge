package com.nextrack.repository;

import com.nextrack.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByIssueKeyOrderByCreatedAtAsc(String issueKey);
}
