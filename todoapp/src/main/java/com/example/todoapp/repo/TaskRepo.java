package com.example.todoapp.repo;


import com.example.todoapp.model.TaskModel;
import com.example.todoapp.model.TaskStatusCountDTO;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
//never extend class for repo always interface
public interface TaskRepo
        extends ReactiveCrudRepository<TaskModel, Long> {

    Flux<TaskModel> findAllByStatus(String status);

    Flux<TaskModel> findByTitleContaining(String title);

    @Query("SELECT status, COUNT(*) AS totalTasks " +
            "FROM tasks WHERE status = :status GROUP BY status")
    Mono<TaskStatusCountDTO> countTasksByStatus(@Param("status") String status);

}