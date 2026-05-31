package com.portfolio.taskmanager.dto;

import com.portfolio.taskmanager.domain.Task;
import com.portfolio.taskmanager.domain.TaskStatus;
import java.time.Instant;

/**
 * API representation of a task returned to clients.
 */
public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
