package com.teste.todo.service;

import com.teste.todo.entity.Task;
import com.teste.todo.entity.Task.Status;
import com.teste.todo.entity.User;
import com.teste.todo.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<Task> getTasks(User user, Status status, LocalDateTime from, LocalDateTime to) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Usuário inválido para busca de tarefas.");
        }
        return taskRepository.findByUserWithFilters(user.getId(), status, from, to);
    }
    @Transactional(readOnly = true)
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada com ID: " + id));
    }

    @Transactional
    public Task createTask(Task task, User user) {
        task.setUser(user);
        if (task.getStatus() == null) task.setStatus(Status.PENDING);
        if (task.getCreationDate() == null) task.setCreationDate(LocalDateTime.now());
        return taskRepository.save(task);
    }

    @Transactional
    public Task updateTask(Long id, Task updatedTask, User user) {
        Task task = taskRepository.findById(id).orElseThrow();
        ensureOwner(task, user);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setDueDate(updatedTask.getDueDate());
        if (updatedTask.getStatus() != null) {
            task.setStatus(updatedTask.getStatus());
        }
        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id, User user) {
        Task task = taskRepository.findById(id).orElseThrow();
        ensureOwner(task, user);
        taskRepository.delete(task);
    }

    @Transactional
    public Task updateStatus(Long id, Status status, User user) {
        Task task = taskRepository.findById(id).orElseThrow();
        ensureOwner(task, user);
        task.setStatus(status);
        return taskRepository.save(task);
    }

    private void ensureOwner(Task task, User user) {
        if (task.getUser() == null || user == null || task.getUser().getId() == null || user.getId() == null
                || !task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }
    }
}
