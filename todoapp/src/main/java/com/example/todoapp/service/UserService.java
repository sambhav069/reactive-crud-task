package com.example.todoapp.service;


import com.example.todoapp.model.TaskWithUserDTO;
import com.example.todoapp.model.UserModel;
import com.example.todoapp.repo.TaskRepo;
import com.example.todoapp.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;



@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public Flux<UserModel> fetchAllUsers()
    {
        return userRepo.findAll();
    }

    public Mono<UserModel> findbyid (Long id) {
        return userRepo.findById(id);
    }

    public Mono<UserModel> save(UserModel user) {
        return userRepo.save(user);
    }

    public Mono<UserModel> update(UserModel user) {
        return userRepo.findById(user.getUsersid())
                .flatMap(existingUser -> {

                    existingUser.setUsername(user.getUsername());
                    existingUser.setEmail(user.getEmail());
                    existingUser.setPassword(user.getPassword());

                    return userRepo.save(existingUser);
                });
    }

    public Mono<Void> delete(Long id) {
        return userRepo.deleteById(id);
    }

    public Flux<TaskWithUserDTO>  findTasksByUserId(Long userId)
    {
        return userRepo.findTasksByUserId(userId);
    }
}