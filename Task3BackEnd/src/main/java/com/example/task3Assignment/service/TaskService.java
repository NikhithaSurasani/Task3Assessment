package com.example.task3Assignment.service;

import com.example.task3Assignment.exception.NotFoundException;
import com.example.task3Assignment.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class TaskService {
        private final Map<Long, Task> taskStore = new HashMap<>();
        private Long idCounter = 1L;

        public List<Task> getAllTasks() {
            return new ArrayList<>(taskStore.values());
        }

        public Task createTask(Task task) {
            task.setId(idCounter++);
            taskStore.put(task.getId(), task);
            return task;
        }

        public Task updateTask(Long id, Task updatedTask) {
            Task existing = taskStore.get(id);
            if (existing == null) {
                throw new NotFoundException(id);
            }

            updatedTask.setId(id);
            taskStore.put(id, updatedTask);
            return updatedTask;
        }

        public void deleteTask(Long id) {
            if (!taskStore.containsKey(id)) {
                throw new NotFoundException(id);
            }
            taskStore.remove(id);
        }

        public List<Task> getTasksByStatus(String status) {
            List<Task> result = new ArrayList<>();
            for (Task task : taskStore.values()) {
                if (task.getStatus().equalsIgnoreCase(status)) {
                    result.add(task);
                }
            }
            return result;
        }
    }


