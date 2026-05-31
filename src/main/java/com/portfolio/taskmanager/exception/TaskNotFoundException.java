package com.portfolio.taskmanager.exception;

/**
 * Thrown when a task cannot be located by its identifier.
 */
public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("Task not found with id: " + id);
    }
}
