package com.example.todoapp.controller;

import com.example.todoapp.model.TaskModel;
import com.example.todoapp.model.TaskStatusCountDTO;
import com.example.todoapp.service.TaskServiceImpl;
import com.example.todoapp.wrappercustom.wraper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskServiceImpl taskService;

    @GetMapping("/findall")
    public Mono<ResponseEntity<wraper>> findAll() {
        return taskService.findAll();
    }

    @GetMapping("/findbyid/{var_id}")
    public Mono<ResponseEntity<wraper>> findById(@PathVariable("var_id") Long var_id) {
        return taskService.findById(var_id);
    }

    @GetMapping("/findbytitle/{var_id}")
    public Mono<ResponseEntity<wraper>> findByTitle(@PathVariable("var_id") String var_id) {
        return taskService.findByTitle(var_id);
    }

    @GetMapping("/findbystatus/{var_id}")
    public Mono<ResponseEntity<wraper>> findByStatus(@PathVariable("var_id") String var_id) {
        return taskService.findByStatus(var_id);
    }

    @PutMapping("/update/{id}")
    public Mono<ResponseEntity<wraper>> update(@PathVariable Long id, @RequestBody TaskModel var1) {
        return taskService.update(id, var1);
    }

    @PostMapping("/create")
    public Mono<ResponseEntity<wraper>> create(@RequestBody TaskModel var1) {
        return taskService.create(var1);
    }

    @DeleteMapping("/delete/{var_id}")
    public Mono<ResponseEntity<wraper>> delete(@PathVariable("var_id") Long var_id) {
        return taskService.delete(var_id);
    }

    @GetMapping("/status/{str}")
    public Mono<ResponseEntity<wraper>> getStatus(@PathVariable String str) {
        return taskService.countTasksByStatus(str);
    }
}