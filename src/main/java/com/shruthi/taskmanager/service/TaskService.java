package com.shruthi.taskmanager.service;

import com.shruthi.taskmanager.dto.CreateTaskRequest;
import com.shruthi.taskmanager.dto.TaskResponse;
import com.shruthi.taskmanager.entity.Task;
import com.shruthi.taskmanager.exception.TaskNotFoundException;
import com.shruthi.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TaskService {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskResponse createTask(CreateTaskRequest request) {
        logger.info("Creating task with title: {}", request.getTitle());

        Task task=new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCategory(request.getCategory());
        task.setCompleted(
                request.getCompleted() != null
                        ? request.getCompleted()
                        : false
        );

        Task savedTask = repository.save(task);

        TaskResponse response = new TaskResponse();
        response.setId(savedTask.getId());
        response.setTitle(savedTask.getTitle());
        response.setDescription(savedTask.getDescription());
        response.setCompleted(savedTask.getCompleted());
        response.setCreatedAt(savedTask.getCreatedAt());
        response.setCategory(savedTask.getCategory());

        logger.info("Task created successfully with id {}", response.getId());
        return response;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task getTaskById(Long id) {
        logger.info("Fetching task with id {}", id);

        return repository.findById(id)
                .orElseThrow(() -> {
                        logger.warn("Task not found with id {}", id);
        return new TaskNotFoundException("Task not found with id " + id);
    });
    }

    public Task updateTask(Long id, Task updatedTask) {
        logger.info("Updating task with id {}", id);

        Task existingTask = getTaskById(id);

        if (updatedTask.getTitle() != null) {
            existingTask.setTitle(updatedTask.getTitle());
        }

        if (updatedTask.getDescription() != null) {
            existingTask.setDescription(updatedTask.getDescription());
        }

        existingTask.setCompleted(updatedTask.isCompleted());

        Task savedTask = repository.save(existingTask);

        logger.info("Task updated successfully with id {}", id);
        return savedTask;
    }

    public void deleteTaskById(Long id) {
        logger.info("Deleting task with id {}", id);

        getTaskById(id);
        repository.deleteById(id);

        logger.info("Task deleted successfully with id {}", id);
    }

    public Task completeTask(Long id){
        Task completeTask = getTaskById(id);
        completeTask.setCompleted(true);
        return repository.save(completeTask);
    }

}
