package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.taskmanager.entity.TaskPriority;
import java.time.LocalDate;
import java.util.List;
import java.time.LocalDate;
import com.example.taskmanager.dto.TaskStatisticsResponse;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Page<Task> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task getTaskById(String id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));
    }

    public Task updateTask(String id, Task updatedTask) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setDueDate(updatedTask.getDueDate());
        return taskRepository.save(existingTask);
    }

    public void deleteTask(String id) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));

        taskRepository.delete(existingTask);
    }

    public Page<Task> getTasksByCompleted(
            boolean completed,
            Pageable pageable) {

        return taskRepository.findByCompleted(completed, pageable);
    }

    public Page<Task> searchTasksByTitle(
            String title,
            Pageable pageable) {

        return taskRepository.findByTitleContainingIgnoreCase(
                title,
                pageable);
    }
    public TaskResponse toTaskResponse(Task task) {

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setCompleted(task.isCompleted());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        response.setPriority(task.getPriority());
        response.setDueDate(task.getDueDate());
        response.setPriorityLevel(task.getPriorityLevel());
        return response;
    }
    public Page<Task> getTasksByPriority(
            TaskPriority priority,
            Pageable pageable) {

        return taskRepository.findByPriority(priority, pageable);
    }
    public Page<Task> getTasksByCompletedAndPriority(
            boolean completed,
            TaskPriority priority,
            Pageable pageable) {

        return taskRepository.findByCompletedAndPriority(
                completed,
                priority,
                pageable);
    }
    public Page<Task> getTasksByDueDate(
            LocalDate dueDate,
            Pageable pageable) {

        return taskRepository.findByDueDate(
                dueDate,
                pageable);
    }
    public List<Task> getOverdueTasks() {
        return taskRepository.findByDueDateBeforeAndCompletedFalse(
                LocalDate.now());
    }
    public List<Task> getUpcomingTasks() {
        return taskRepository.findByDueDateGreaterThanEqualAndCompletedFalse(
                LocalDate.now());
    }
    public Page<Task> getTasksByPriorityOrder(Pageable pageable) {
        return taskRepository.findAllByOrderByPriorityLevelDesc(pageable);
    }
    public long getPendingTaskCount() {
        return taskRepository.countByCompleted(false);
    }

    public long getCompletedTaskCount() {
        return taskRepository.countByCompleted(true);
    }

    public long getTaskCountByPriority(TaskPriority priority) {
        return taskRepository.countByPriority(priority);
    }
    public long getTotalTaskCount() {
        return taskRepository.count();
    }
    public TaskStatisticsResponse getTaskStatistics() {

        TaskStatisticsResponse response = new TaskStatisticsResponse();

        response.setTotal(getTotalTaskCount());
        response.setCompleted(getCompletedTaskCount());
        response.setPending(getPendingTaskCount());

        response.setLowPriority(
                getTaskCountByPriority(TaskPriority.LOW));

        response.setMediumPriority(
                getTaskCountByPriority(TaskPriority.MEDIUM));

        response.setHighPriority(
                getTaskCountByPriority(TaskPriority.HIGH));

        return response;
    }
    public long getOverdueTaskCount() {
        return taskRepository.countByDueDateBeforeAndCompletedFalse(
                LocalDate.now());
    }

    public long getUpcomingTaskCount() {
        return taskRepository.countByDueDateGreaterThanEqualAndCompletedFalse(
                LocalDate.now());
    }
    public Page<Task> getTasksSortedByDueDate(Pageable pageable) {
        return taskRepository.findAllByOrderByDueDateAsc(pageable);
    }
    public Page<Task> getTasksSortedByCreatedAt(Pageable pageable) {
        return taskRepository.findAllByOrderByCreatedAtDesc(pageable);
    }
    public Page<Task> getTasksSortedByUpdatedAt(Pageable pageable) {
        return taskRepository.findAllByOrderByUpdatedAtDesc(pageable);
    }
    public Page<Task> searchTasksByTitleAndCompleted(
            String title,
            boolean completed,
            Pageable pageable) {

        return taskRepository.findByTitleContainingIgnoreCaseAndCompleted(
                title,
                completed,
                pageable);
    }
}