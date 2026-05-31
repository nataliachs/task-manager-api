package com.portfolio.taskmanager.repository;

import com.portfolio.taskmanager.domain.Task;
import com.portfolio.taskmanager.domain.TaskStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Data-access layer for {@link Task} entities.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);
}
