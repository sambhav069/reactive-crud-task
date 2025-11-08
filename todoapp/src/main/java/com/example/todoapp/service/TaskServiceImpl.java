package com.example.todoapp.service;

import com.example.todoapp.model.TaskModel;
import com.example.todoapp.model.TaskStatusCountDTO;
import com.example.todoapp.wrappercustom.wraper;
import com.example.todoapp.repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class TaskServiceImpl {

    @Autowired
    private TaskRepo taskRepo;

    public Mono<ResponseEntity<wraper>> findAll() {
        return taskRepo.findAll()
                .collectList()
                .map(taskList -> ResponseEntity.ok(new wraper(taskList, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "notfound"))));
    }

    public Mono<ResponseEntity<wraper>> findById(Long id) {
        return taskRepo.findById(id)
                .map(task -> ResponseEntity.ok(new wraper(task, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NO_CONTENT)
                        .body(new wraper(null, "notfound"))));
    }

    public Mono<ResponseEntity<wraper>> findByStatus(String status) {
        return taskRepo.findAllByStatus(status)
                .collectList()
                .map(list -> ResponseEntity.ok(new wraper(list, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "notfound"))));
    }

    public Mono<ResponseEntity<wraper>> findByTitle(String title) {
        return taskRepo.findByTitleContaining(title)
                .collectList()
                .map(list -> ResponseEntity.ok(new wraper(list, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "notfound"))));
    }

    public Mono<ResponseEntity<wraper>> create(TaskModel taskModel) {
        return taskRepo.save(taskModel)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(new wraper(saved, null)));
    }

    public Mono<ResponseEntity<wraper>> update(Long id, TaskModel taskModel) {
        return taskRepo.findById(id)
                .flatMap(existing -> {
                    existing.setTitle(taskModel.getTitle());
                    existing.setDescription(taskModel.getDescription());
                    existing.setStatus(taskModel.getStatus());
                    return taskRepo.save(existing);
                })
                .map(updated -> ResponseEntity.ok(new wraper(updated, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "notfound"))));
    }

    public Mono<ResponseEntity<wraper>> delete(Long id) {
        return taskRepo.findById(id)
                .flatMap(task -> taskRepo.deleteById(id)
                        .then(Mono.just(ResponseEntity.ok(new wraper("Deleted", null)))))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "notfound"))));
    }

    public Mono<ResponseEntity<wraper>> countTasksByStatus(String status) {
        return taskRepo.countTasksByStatus(status)
                .map(count -> ResponseEntity.ok(new wraper(count, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "notfound"))));
    }
}