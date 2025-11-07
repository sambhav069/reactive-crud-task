package com.example.todoapp.repo;

import com.example.todoapp.model.TaskModel;
import com.example.todoapp.model.TaskStatusCountDTO;
import com.example.todoapp.model.TaskWithUserDTO;
import com.example.todoapp.model.UserModel;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface UserRepo extends ReactiveCrudRepository
        <UserModel, Long>
{

    @Query("""
    SELECT 
        t.tasksid AS task_id, 
        t.title, 
        t.description, 
        t.status,
        u.usersid AS user_id, 
        u.username, 
        u.email
    FROM tasks t
    INNER JOIN users u ON t.user_id = u.usersid
    WHERE u.usersid = :userId
""")
    Flux<TaskWithUserDTO> findTasksByUserId(Long userId);

}
