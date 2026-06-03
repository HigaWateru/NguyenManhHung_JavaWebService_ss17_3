package demo.ss17_3.service;

import demo.ss17_3.entity.Task;
import demo.ss17_3.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public boolean isTaskOwner(UUID taskId, String username) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));
        return username.equals(task.getOwner());
    }

    public String getTaskCreator(UUID taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));
        return task.getCreatedBy();
    }
}