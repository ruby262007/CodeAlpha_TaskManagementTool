package com.taskflow.backend.service;

import com.taskflow.backend.model.Comment;
import com.taskflow.backend.model.Task;
import com.taskflow.backend.model.User;
import com.taskflow.backend.repository.CommentRepository;
import com.taskflow.backend.repository.TaskRepository;
import com.taskflow.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository,
                          TaskRepository taskRepository,
                          UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Comment addComment(String text, Long taskId, String username) {

        Task task = taskRepository.findById(taskId)
                .orElse(null);

        User user = userRepository.findByUsername(username)
                .orElse(null);

        if (task == null || user == null) {
            return null;
        }

        Comment comment = new Comment(text, user, task);

        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsByTask(Long taskId) {
        return commentRepository.findByTaskId(taskId);
    }

    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}