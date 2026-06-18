package com.nextrack.controller;

import com.nextrack.dto.CommentRequest;
import com.nextrack.entity.Comment;
import com.nextrack.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectKey}/issues/{issueKey}/comments")
@CrossOrigin(origins = "http://localhost:3000")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<Comment> getComments(@PathVariable String issueKey) {
        return commentService.getComments(issueKey);
    }

    @PostMapping
    public ResponseEntity<Comment> addComment(@PathVariable String issueKey,
                                               @Valid @RequestBody CommentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.addComment(issueKey, req));
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable String issueKey,
                                               @PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }
}
