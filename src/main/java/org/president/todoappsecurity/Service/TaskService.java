package org.president.todoappsecurity.Service;

import org.president.todoappsecurity.DTO.TaskDTO;
import org.president.todoappsecurity.DTO.TaskRequest;

import java.util.List;

public interface TaskService {
    List<TaskDTO> getAllTasks();
    TaskDTO createTask(TaskRequest request);
    TaskDTO getTaskById(Long id);
    TaskDTO updateTask(Long id, TaskRequest request);
    void deleteTask(Long id);
}
