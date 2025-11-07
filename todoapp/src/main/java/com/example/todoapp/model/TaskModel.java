package com.example.todoapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("tasks")   // maps to "tasks" table in Postgres
public class TaskModel {

    @Id
    private Long tasksid;

    private String title;
    private String description;
    private String status;
    private int user_id;


}
