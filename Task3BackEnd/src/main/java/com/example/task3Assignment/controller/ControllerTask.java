package com.example.task3Assignment.controller;

import com.example.task3Assignment.model.Task;
import com.example.task3Assignment.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/tasks")
public class ControllerTask {
        private final TaskService service;

        public ControllerTask(TaskService service) {
            this.service = service;
        }
        @GetMapping
        public ResponseEntity<List<Task>> getTasks(
                @RequestParam(required = false) String status) {

            if (status != null) {
                return ResponseEntity.ok(service.getTasksByStatus(status));
            }
            return ResponseEntity.ok(service.getAllTasks());
        }
        @PostMapping
        public ResponseEntity<Task> createTask(@RequestBody Task task) {
            Task created = service.createTask(task);
            return ResponseEntity.status(201).body(created);
        }
        @PutMapping("/{id}")
        public ResponseEntity<Task> updateTask(
                @PathVariable Long id,
                @RequestBody Task task) {

            return ResponseEntity.ok(service.updateTask(id, task));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
            service.deleteTask(id);
            return ResponseEntity.noContent().build();
        }
    }


