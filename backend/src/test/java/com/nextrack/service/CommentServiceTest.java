package com.nextrack.service;

import com.nextrack.dto.CommentRequest;
import com.nextrack.entity.Comment;
import com.nextrack.entity.User;
import com.nextrack.repository.CommentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock private CommentRepository commentRepository;
    @Mock private UserService userService;
    @Mock private IssueService issueService;

    @InjectMocks
    private CommentService commentService;

    @Test
    void getComments_returnsOrderedList() {
        Comment c = new Comment("Hello", 1L, "Alice", "NEX-1");
        when(commentRepository.findByIssueKeyOrderByCreatedAtAsc("NEX-1")).thenReturn(List.of(c));
        assertThat(commentService.getComments("NEX-1")).hasSize(1);
    }

    @Test
    void addComment_withValidAuthor_savesComment() {
        User author = new User("Alice", "alice@test.com");
        when(userService.getUser(1L)).thenReturn(author);
        doNothing().when(issueService).assertIssueExists("NEX-1");
        Comment saved = new Comment("Hi", 1L, "Alice", "NEX-1");
        when(commentRepository.save(any())).thenReturn(saved);

        CommentRequest req = new CommentRequest("Hi", 1L);
        Comment result = commentService.addComment("NEX-1", req);
        assertThat(result.getBody()).isEqualTo("Hi");
        assertThat(result.getAuthorName()).isEqualTo("Alice");
    }

    @Test
    void deleteComment_whenNotFound_throwsException() {
        when(commentRepository.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> commentService.deleteComment(99L))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Comment not found");
    }
}
