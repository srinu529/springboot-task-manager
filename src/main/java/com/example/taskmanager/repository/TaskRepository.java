package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.taskmanager.entity.TaskPriority;
import java.util.List;
import java.time.LocalDate;

public interface TaskRepository extends MongoRepository<Task, String> {

    Page<Task> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Task> findByCompleted(boolean completed, Pageable pageable);
    Page<Task> findByPriority(TaskPriority priority, Pageable pageable);
    Page<Task> findByCompletedAndPriority(
            boolean completed,
            TaskPriority priority,
            Pageable pageable);
    Page<Task> findByDueDate(
            LocalDate dueDate,
            Pageable pageable);
    List<Task> findByDueDateBeforeAndCompletedFalse(LocalDate date);
    List<Task> findByDueDateGreaterThanEqualAndCompletedFalse(
            LocalDate date);
    Page<Task> findAllByOrderByPriorityLevelDesc(Pageable pageable);
    long countByCompleted(boolean completed);

    long countByPriority(TaskPriority priority);
    long countByDueDateBeforeAndCompletedFalse(LocalDate date);

    long countByDueDateGreaterThanEqualAndCompletedFalse(LocalDate date);
    Page<Task> findAllByOrderByDueDateAsc(Pageable pageable);
    Page<Task> findAllByOrderByCreatedAtDesc(Pageable pageable);
    Page<Task> findAllByOrderByUpdatedAtDesc(Pageable pageable);
    Page<Task> findByTitleContainingIgnoreCaseAndCompleted(
            String title,
            boolean completed,
            Pageable pageable);
}
