package com.teste.todo.controller;

import com.teste.todo.dto.TaskDTO;
import com.teste.todo.entity.Task;
import com.teste.todo.entity.Task.Status;
import com.teste.todo.entity.User;
import com.teste.todo.repository.UserRepository;
import com.teste.todo.service.TaskService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserRepository userRepository;

    public TaskController(TaskService taskService, UserRepository userRepository) {
        this.taskService = taskService;
        this.userRepository = userRepository;
    }

    // GET /tasks?status=COMPLETED&from=2025-08-01T00:00:00&to=2025-08-31T23:59:59
    @GetMapping
    public List<TaskDTO> getTasks(
            Authentication auth,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();

        List<Task> result = taskService.getTasks(user, status, from, to);
        return result.stream().map(TaskDTO::of).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getById(id));
    }

    @PostMapping
    public TaskDTO createTask(@RequestBody Task payload, Authentication auth) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        Task saved = taskService.createTask(payload, user);
        return TaskDTO.of(saved);
    }

    @PutMapping("/{id}")
    public TaskDTO updateTask(@PathVariable Long id, @RequestBody Task payload, Authentication auth) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        Task updated = taskService.updateTask(id, payload, user);
        return TaskDTO.of(updated);
    }

    @PatchMapping("/{id}/status")
    public TaskDTO updateStatus(@PathVariable Long id, @RequestParam Status status, Authentication auth) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        Task updated = taskService.updateStatus(id, status, user);
        return TaskDTO.of(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, Authentication auth) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        taskService.deleteTask(id, user);
        return ResponseEntity.noContent().build();
    }
}
