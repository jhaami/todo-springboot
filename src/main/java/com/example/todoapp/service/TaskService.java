package com.example.todoapp.service;

import com.example.todoapp.models.Task;
import com.example.todoapp.repository.TaskRepositor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private  final TaskRepositor taskRepositor;

    public TaskService(TaskRepositor taskRepositor) {
        this.taskRepositor = taskRepositor;
    }

    public List<Task> getAllTask() {
        return taskRepositor.findAll();
    }

    public void createTask(String title) {
        Task task= new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepositor.save(task);
    }

    public void deleteTask(Long id) {
        taskRepositor.deleteById(id);
    }

    public void toggleTask(Long id) {
        Task task = taskRepositor.findById(id).
                orElseThrow(()-> new IllegalArgumentException("Invalid task id"));
        task.setCompleted(!task.isCompleted());
        taskRepositor.save(task);
    }
}

