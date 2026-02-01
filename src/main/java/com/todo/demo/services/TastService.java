package com.todo.demo.services;

import com.todo.demo.models.Task;
import com.todo.demo.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TastService {

    public TaskRepository taskRepository;

    @Autowired
    public TastService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task newTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }




}
