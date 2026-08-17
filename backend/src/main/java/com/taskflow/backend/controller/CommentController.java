package com.taskflow.backend.controller;

import com.taskflow.backend.model.Comment;
import com.taskflow.backend.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<Comment> addComment(
            @RequestBody CommentRequest request) {

        Comment comment = commentService.addComment(
                request.text(),
                request.taskId(),
                request.username()
        );

        if (comment == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(comment);
    }

    @GetMapping("/task/{taskId}")
    public List<Comment> getComments(
            @PathVariable Long taskId) {

        return commentService.getCommentsByTask(taskId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long id) {

        commentService.deleteComment(id);

        return ResponseEntity.noContent().build();
    }

    public record CommentRequest(
            String text,
            Long taskId,
            String username
    ) {
    }
}