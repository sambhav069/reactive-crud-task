package com.example.todoapp.controller;

import com.example.todoapp.model.TaskWithUserDTO;
import com.example.todoapp.model.UserModel;
import com.example.todoapp.service.UserService;
import com.example.todoapp.wrappercustom.wraper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    public UserService userService;

    @GetMapping("/all")
    public Mono<ResponseEntity<wraper>> fetchAllUsers() {
        return userService.fetchAllUsers();
    }

    @GetMapping("/user/{id}")
    public Mono<ResponseEntity<wraper>> fetchUser(@PathVariable Long id) {
        return userService.findbyid(id);
    }

    @PostMapping("/save")
    public Mono<ResponseEntity<wraper>> save(@RequestBody UserModel user) {
        return userService.save(user);
    }

    @DeleteMapping("/del/{id}")
    public Mono<ResponseEntity<wraper>> deleteUser(@PathVariable Long id) {
        return userService.delete(id);
    }

    @PutMapping("/update")
    public Mono<ResponseEntity<wraper>> update(@RequestBody UserModel user) {
        return userService.update(user);
    }

    @GetMapping("/TasksByUserId/{id}")
    public Mono<ResponseEntity<wraper>> findTasksByUserId(@PathVariable Long id) {
        return userService.findTasksByUserId(id);
    }
}