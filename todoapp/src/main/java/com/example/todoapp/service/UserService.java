package com.example.todoapp.service;

import com.example.todoapp.model.TaskWithUserDTO;
import com.example.todoapp.model.UserModel;
import com.example.todoapp.repo.UserRepo;
import com.example.todoapp.wrappercustom.wraper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public Mono<ResponseEntity<wraper>> fetchAllUsers() {
        return userRepo.findAll()
                .collectList()
                .map(users -> ResponseEntity.ok(new wraper(users, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "No users found"))));
    }

    public Mono<ResponseEntity<wraper>> findbyid(Long id) {
        return userRepo.findById(id)
                .map(user -> ResponseEntity.ok(new wraper(user, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "User not found"))));
    }

    public Mono<ResponseEntity<wraper>> save(UserModel user) {
        return userRepo.save(user)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(new wraper(saved, null)));
    }

    public Mono<ResponseEntity<wraper>> update(UserModel user) {
        return userRepo.findById(user.getUsersid())
                .flatMap(existingUser -> {
                    existingUser.setUsername(user.getUsername());
                    existingUser.setEmail(user.getEmail());
                    existingUser.setPassword(user.getPassword());
                    return userRepo.save(existingUser);
                })
                .map(updated -> ResponseEntity.ok(new wraper(updated, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "User not found"))));
    }

    public Mono<ResponseEntity<wraper>> delete(Long id) {
        return userRepo.findById(id)
                .flatMap(user -> userRepo.deleteById(id)
                        .then(Mono.just(ResponseEntity.ok(new wraper("User deleted", null)))))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "User not found"))));
    }

    public Mono<ResponseEntity<wraper>> findTasksByUserId(Long userId) {
        return userRepo.findTasksByUserId(userId)
                .collectList()
                .map(tasks -> ResponseEntity.ok(new wraper(tasks, null)))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new wraper(null, "No tasks found for user"))));
    }
}