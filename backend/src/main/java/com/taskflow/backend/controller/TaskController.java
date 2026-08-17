package com.taskflow.backend.controller;

import com.taskflow.backend.model.Task;
import com.taskflow.backend.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/project/{projectId}")
    public List<Task> getTasksByProject(
            @PathVariable Long projectId) {

        return taskService.getTasksByProject(projectId);
    }

    @GetMapping("/user/{userId}")
    public List<Task> getTasksByUser(
            @PathVariable Long userId) {

        return taskService.getTasksByUser(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(
            @PathVariable Long id) {

        Task task = taskService.getTaskById(id);

        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
            @RequestBody TaskRequest request) {

        Task task = taskService.createTask(
                request.title(),
                request.description(),
                request.projectId(),
                request.username()
        );

        if (task == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @RequestBody UpdateTaskRequest request) {

        Task task = taskService.updateTask(
                id,
                request.completed()
        );

        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.noContent().build();
    }

    public record TaskRequest(
            String title,
            String description,
            Long projectId,
            String username
    ) {
    }

    public record UpdateTaskRequest(
            boolean completed
    ) {
    }
}