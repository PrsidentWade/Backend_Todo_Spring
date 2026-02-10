package org.president.todoappsecurity.Controller;

import lombok.RequiredArgsConstructor;
import org.president.todoappsecurity.DTO.TaskDTO;
import org.president.todoappsecurity.DTO.TaskRequest;
import org.president.todoappsecurity.Service.TaskServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskServiceImpl taskService;

    @GetMapping
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }
    @PostMapping
    public TaskDTO createTask(@RequestBody TaskRequest request) {
        return taskService.createTask(request);
    }
    @GetMapping("/{id}")
    public TaskDTO getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }
    @PutMapping("/{id}")
    public TaskDTO updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        return taskService.updateTask(id, request);
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}
