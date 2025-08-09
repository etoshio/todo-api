package com.teste.todo.repository;

import com.teste.todo.entity.Task;
import com.teste.todo.entity.Task.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("""
        SELECT t
          FROM Task t
         WHERE t.user.id = :userId
           AND t.status = COALESCE(:status, t.status)
           AND t.creationDate BETWEEN COALESCE(:from, t.creationDate)
                                  AND COALESCE(:to,   t.creationDate)
         ORDER BY t.creationDate DESC
        """)
    List<Task> findByUserWithFilters(@Param("userId") Long userId,
                                     @Param("status") Status status,
                                     @Param("from") LocalDateTime from,
                                     @Param("to") LocalDateTime to);
}
