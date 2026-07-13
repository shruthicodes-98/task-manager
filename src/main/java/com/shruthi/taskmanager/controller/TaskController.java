package com.shruthi.taskmanager.controller;

import com.shruthi.taskmanager.dto.CreateTaskRequest;
import com.shruthi.taskmanager.dto.TaskResponse;
import com.shruthi.taskmanager.entity.Task;
import com.shruthi.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody CreateTaskRequest request) {
        return service.createTask(request);
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return service.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return service.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,
                           @RequestBody Task task) {
        return service.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        service.deleteTaskById(id);
    }

    @PutMapping("/{id}/complete")
    public Task markTaskAsCompleted(@PathVariable Long id){
        return service.completeTask(id);
    }
}
