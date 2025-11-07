package com.example.todoapp.controller;


import com.example.todoapp.model.TaskModel;

import com.example.todoapp.model.TaskStatusCountDTO;
import com.example.todoapp.service.TaskServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.example.todoapp.service.TaskService;
@RestController

//base path for all api
@RequestMapping("/tasks")
public class TaskController{

@Autowired
private TaskServiceImpl taskService ;


    @GetMapping("/findall")
    public Flux<TaskModel> findAll(){
        return taskService.findAll();
    }

    @GetMapping("/findbyid/{var_id}")
    public Mono<TaskModel> findById(@PathVariable("var_id") Long var_id){
        return taskService.findById(var_id);
    }

    @GetMapping("/findbytitle/{var_id}")
    public Flux<TaskModel> findByTitle(@PathVariable("var_id") String var_id){
        return taskService.findByTitle(var_id);
    }

    @GetMapping("/findbystatus/{var_id}")
    public Flux<TaskModel> findByStatus(@PathVariable("var_id") String var_id){
        return taskService.findByStatus(var_id);
    }

    @PutMapping("/update/{id}")
    public Mono<TaskModel> update(@PathVariable Long id , @RequestBody TaskModel var1){
        return  taskService.update(id, var1);
    }

    @PostMapping("/create")
    public Mono<TaskModel> create(@RequestBody TaskModel var1){
        return  taskService.create(var1);
    }

    @DeleteMapping("/delete/{var_id}")
    public Mono<Void> delete(@PathVariable("var_id") Long var_id){
        return taskService.delete(var_id);

    }

    @GetMapping("/status/{str}")
    public Mono<TaskStatusCountDTO> getStatus(@PathVariable String str){
        return taskService.countTasksByStatus(str);
    }


}
