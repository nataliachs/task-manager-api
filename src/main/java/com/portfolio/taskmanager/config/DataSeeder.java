package com.portfolio.taskmanager.config;

import com.portfolio.taskmanager.domain.Task;
import com.portfolio.taskmanager.domain.TaskStatus;
import com.portfolio.taskmanager.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Seeds sample data so the API has content to explore on first run.
 * Disabled under the "test" profile to keep tests deterministic.
 */
@Configuration
@Profile("!test")
public class DataSeeder {

    @Bean
    CommandLineRunner seedTasks(TaskRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(new Task(
                    "Set up CI pipeline",
                    "Configure GitHub Actions to build and test on every push.",
                    TaskStatus.DONE));
            repository.save(new Task(
                    "Write API documentation",
                    "Expose interactive Swagger UI for all endpoints.",
                    TaskStatus.IN_PROGRESS));
            repository.save(new Task(
                    "Add integration tests",
                    "Cover the controller layer end to end with MockMvc.",
                    TaskStatus.TODO));
        };
    }
}
