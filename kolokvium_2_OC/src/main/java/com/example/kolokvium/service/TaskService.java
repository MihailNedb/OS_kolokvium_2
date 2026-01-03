
package com.example.kolokvium.service;

import com.example.kolokvium.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final Map<Long, Task> tasks = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Task getTaskById(Long id) {
        return tasks.get(id);
    }

    public Task createTask(Task task) {
        task.setId(idCounter.getAndIncrement());
        tasks.put(task.getId(), task);
        return task;
    }

    public Task updateTask(Long id, Task task) {
        task.setId(id);
        tasks.put(id, task);
        return task;
    }

    public boolean deleteTask(Long id) {
        return tasks.remove(id) != null;
    }
}
