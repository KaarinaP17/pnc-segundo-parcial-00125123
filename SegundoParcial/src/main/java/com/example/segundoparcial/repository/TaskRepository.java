package com.example.segundoparcial.repository;

import com.example.segundoparcial.domain.entity.Task;
import com.example.segundoparcial.domain.enums.Priority;
import com.example.segundoparcial.domain.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    boolean existsByTitleIgnoreCase(String title);

    List<Task> findByStatusAndPriority(Status status, Priority priority);
    List<Task> findByStatus(Status status);
    List<Task> findByPriority(Priority priority);
}