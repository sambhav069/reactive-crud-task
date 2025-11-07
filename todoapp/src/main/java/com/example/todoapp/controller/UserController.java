package com.example.todoapp.controller;


import com.example.todoapp.model.TaskWithUserDTO;
import com.example.todoapp.model.UserModel;
import com.example.todoapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    public UserService userService;



    @GetMapping("/all")
    public Flux<UserModel> fetchAllUsers() {
        return userService.fetchAllUsers();
    }

    @GetMapping("/user/{id}")
    public Mono<UserModel> fetchUser(@PathVariable Long id){
        return userService.findbyid(id);
    }

    @PostMapping("/save")
    public Mono<UserModel> save(@RequestBody UserModel user){
        return userService.save(user);
    }
    @DeleteMapping("/del/{id}")
    public Mono<Void> deleteUser(@PathVariable Long id){
        return userService.delete(id);
    }

    @PutMapping("/update")
    public Mono<UserModel> update(@RequestBody UserModel user){
        return userService.update(user);
    }

    @GetMapping("/TasksByUserId/{id}")
    public Flux<TaskWithUserDTO> findTasksByUserId(@PathVariable Long id){
        return userService.findTasksByUserId(id);
    }
}