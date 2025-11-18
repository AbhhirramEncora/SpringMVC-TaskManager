package com.taskmanager.repository;

import com.taskmanager.model.Task;
import java.util.List;

public interface TaskRepository {
    void save(Task task);
    List<Task> findAll();
    void markComplete(int id);
}
