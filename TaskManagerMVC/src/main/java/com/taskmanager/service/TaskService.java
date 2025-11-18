package com.taskmanager.service;

import com.taskmanager.model.Task;
import java.util.List;

public interface TaskService {
    void addTask(Task task);
    List<Task> getAllTasks();
    void completeTask(int id);
}
