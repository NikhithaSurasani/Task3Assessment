package com.example.task3Assignment.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
        private Long id;
        private String title;
        private String description;
        private String status;
        private String assignee;
        private String priority;
        private LocalDate dueDate;
    }


