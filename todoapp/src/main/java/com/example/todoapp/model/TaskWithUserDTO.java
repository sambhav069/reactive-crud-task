package com.example.todoapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskWithUserDTO {

    private Long taskId;
    private String title;
    private String description;
    private String status;

    private Long userId;
    private String username;
    private String email;
}
