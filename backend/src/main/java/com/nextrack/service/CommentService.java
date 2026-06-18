package com.nextrack.service;

import com.nextrack.dto.CommentRequest;
import com.nextrack.entity.Comment;
import com.nextrack.entity.User;
import com.nextrack.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserService userService;
    private final IssueService issueService;

    public CommentService(CommentRepository commentRepository,
                          UserService userService,
                          IssueService issueService) {
        this.commentRepository = commentRepository;
        this.userService = userService;
        this.issueService = issueService;
    }

    public List<Comment> getComments(String issueKey) {
        return commentRepository.findByIssueKeyOrderByCreatedAtAsc(issueKey);
    }

    public Comment addComment(String issueKey, CommentRequest req) {
        issueService.assertIssueExists(issueKey);
        User author = userService.getUser(req.authorId());
        Comment comment = new Comment(req.body(), author.getId(), author.getName(), issueKey);
        return commentRepository.save(comment);
    }

    public void deleteComment(Long commentId) {
        if (!commentRepository.existsById(commentId)) {
            throw new RuntimeException("Comment not found: " + commentId);
        }
        commentRepository.deleteById(commentId);
    }
}
