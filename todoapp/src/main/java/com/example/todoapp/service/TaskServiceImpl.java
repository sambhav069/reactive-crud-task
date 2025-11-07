package com.example.todoapp.service;


import com.example.todoapp.model.TaskModel;
import com.example.todoapp.model.TaskStatusCountDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.example.todoapp.repo.TaskRepo;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepo taskRepo;

    @Override
    public Flux<TaskModel> findAll() {
        return taskRepo.findAll();
    }

    @Override
    public Mono<TaskModel> findById(Long id) {
        return taskRepo.findById(id);
    }

    @Override
    public Flux<TaskModel> findByStatus(String  status) {
        return taskRepo.findAllByStatus(status);
    }

    @Override
    public Flux<TaskModel> findByTitle(String title) {
        return taskRepo.findByTitleContaining(title);
    }

    @Override
    public Mono<TaskModel> create(TaskModel taskModel) {
        return taskRepo.save(taskModel);
    }

    @Override
    public Mono<TaskModel> update(Long id, TaskModel taskModel) {
        return taskRepo.findById(id)
                .flatMap(task -> {
                    task.setTitle(taskModel.getTitle());
                    task.setDescription(taskModel.getDescription());
                    task.setStatus(taskModel.getStatus());
                    return taskRepo.save(task);
                });
    }

    @Override
    public Mono<Void> delete(Long id) {
        return taskRepo.deleteById(id);
    }

    public Mono<TaskStatusCountDTO>  countTasksByStatus(String status) {
        return taskRepo.countTasksByStatus(status);
    }


}
