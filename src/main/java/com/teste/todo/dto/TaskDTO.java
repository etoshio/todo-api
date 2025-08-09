package com.teste.todo.dto;

import com.teste.todo.entity.Task;
import com.teste.todo.entity.Task.Status;

import java.time.LocalDateTime;

public record TaskDTO(
        Long id,
        String title,
        String description,
        LocalDateTime creationDate,
        LocalDateTime dueDate,
        Status status
) {
    public static TaskDTO of(Task t) {
        return new TaskDTO(
                t.getId(), t.getTitle(), t.getDescription(),
                t.getCreationDate(), t.getDueDate(), t.getStatus()
        );
    }
}
