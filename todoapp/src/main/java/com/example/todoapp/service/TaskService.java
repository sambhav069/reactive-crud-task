package com.example.todoapp.service;


import com.example.todoapp.model.TaskModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TaskService {
    Flux<TaskModel> findAll();
    Mono<TaskModel> findById(Long id);
    Flux<TaskModel> findByStatus(String status);
    Flux<TaskModel> findByTitle(String title);
    Mono<TaskModel> create(TaskModel taskModel);
    Mono<TaskModel> update(Long id, TaskModel taskModel);
    Mono<Void> delete(Long id);

}
