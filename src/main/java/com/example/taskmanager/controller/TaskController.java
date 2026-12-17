package com.example.taskmanager.controller;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.dto.TaskStatisticsResponse;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.TaskPriority;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Task Manager!";
    }

    @GetMapping("/api/tasks")
    public Page<TaskResponse> getAllTasks(Pageable pageable) {

        Page<Task> tasks = taskService.getAllTasks(pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @PostMapping("/api/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(
            @Valid @RequestBody TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task savedTask = taskService.createTask(task);

        return taskService.toTaskResponse(savedTask);
    }

    @GetMapping("/api/tasks/{id}")
    public TaskResponse getTaskById(@PathVariable String id) {

        Task task = taskService.getTaskById(id);

        return taskService.toTaskResponse(task);
    }

    @PutMapping("/api/tasks/{id}")
    public TaskResponse updateTask(
            @PathVariable String id,
            @Valid @RequestBody TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task updatedTask = taskService.updateTask(id, task);

        return taskService.toTaskResponse(updatedTask);
    }

    @DeleteMapping("/api/tasks/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable String id) {

        taskService.deleteTask(id);
    }

    @GetMapping("/api/tasks/status/{completed}")
    public Page<TaskResponse> getTasksByCompleted(
            @PathVariable boolean completed,
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksByCompleted(
                        completed,
                        pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @GetMapping("/api/tasks/search")
    public Page<TaskResponse> searchTasksByTitle(
            @RequestParam String title,
            Pageable pageable) {

        Page<Task> tasks =
                taskService.searchTasksByTitle(
                        title,
                        pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @GetMapping("/api/tasks/priority/{priority}")
    public Page<TaskResponse> getTasksByPriority(
            @PathVariable TaskPriority priority,
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksByPriority(
                        priority,
                        pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @GetMapping("/api/tasks/filter")
    public Page<TaskResponse> filterTasks(
            @RequestParam boolean completed,
            @RequestParam TaskPriority priority,
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksByCompletedAndPriority(
                        completed,
                        priority,
                        pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @GetMapping("/api/tasks/due-date/{dueDate}")
    public Page<TaskResponse> getTasksByDueDate(
            @PathVariable LocalDate dueDate,
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksByDueDate(
                        dueDate,
                        pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @GetMapping("/api/tasks/overdue")
    public List<TaskResponse> getOverdueTasks() {

        List<Task> tasks = taskService.getOverdueTasks();

        return tasks.stream()
                .map(taskService::toTaskResponse)
                .toList();
    }

    @GetMapping("/api/tasks/upcoming")
    public List<TaskResponse> getUpcomingTasks() {

        List<Task> tasks = taskService.getUpcomingTasks();

        return tasks.stream()
                .map(taskService::toTaskResponse)
                .toList();
    }

    @GetMapping("/api/tasks/sort/priority")
    public Page<TaskResponse> getTasksSortedByPriority(
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksByPriorityOrder(pageable);

        return tasks.map(taskService::toTaskResponse);
    }

    @GetMapping("/api/tasks/statistics")
    public TaskStatisticsResponse getTaskStatistics() {

        return taskService.getTaskStatistics();
    }
    @GetMapping("/api/tasks/sort/due-date")
    public Page<TaskResponse> getTasksSortedByDueDate(
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksSortedByDueDate(pageable);

        return tasks.map(taskService::toTaskResponse);
    }
    @GetMapping("/api/tasks/sort/created-date")
    public Page<TaskResponse> getTasksSortedByCreatedAt(
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksSortedByCreatedAt(pageable);

        return tasks.map(taskService::toTaskResponse);
    }
    @GetMapping("/api/tasks/sort/updated-date")
    public Page<TaskResponse> getTasksSortedByUpdatedAt(
            Pageable pageable) {

        Page<Task> tasks =
                taskService.getTasksSortedByUpdatedAt(pageable);

        return tasks.map(taskService::toTaskResponse);
    }
    @GetMapping("/api/tasks/search/status")
    public Page<TaskResponse> searchTasksByTitleAndCompleted(
            @RequestParam String title,
            @RequestParam boolean completed,
            Pageable pageable) {

        Page<Task> tasks =
                taskService.searchTasksByTitleAndCompleted(
                        title,
                        completed,
                        pageable);

        return tasks.map(taskService::toTaskResponse);
    }
}