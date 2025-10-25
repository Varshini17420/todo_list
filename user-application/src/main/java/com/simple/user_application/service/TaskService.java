package com.simple.user_application.service;

import com.simple.user_application.model.Task;
import com.simple.user_application.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return repo.findById(id);
    }

    public Task addTask(Task task) {
        return repo.save(task);
    }

    public Task updateTask(Long id, Task updatedTask) {
        return repo.findById(id).map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setTag(updatedTask.getTag());
            task.setPriority(updatedTask.getPriority());
            task.setStatus(updatedTask.getStatus());
            return repo.save(task);
        }).orElse(null);
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    public List<Task> filterByTag(String tag) {
        return repo.findByTag(tag);
    }

    public List<Task> filterByPriority(String priority) {
        return repo.findByPriority(priority);
    }
}
