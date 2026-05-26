package com.example.segundoparcial.controller;

import com.example.segundoparcial.domain.enums.Priority;
import com.example.segundoparcial.domain.enums.Status;
import com.example.segundoparcial.dto.request.GeneralResponse;
import com.example.segundoparcial.dto.request.TaskDTO.TaskRequestDTO;
import com.example.segundoparcial.dto.response.TaskResponseDTO;
import com.example.segundoparcial.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<GeneralResponse> createTask(@Valid @RequestBody TaskRequestDTO request) {
        TaskResponseDTO created = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(GeneralResponse.builder()
                        .data(created)
                        .message("La tarea ha sido creada exitosamente")
                        .build());
    }

    @GetMapping
    public ResponseEntity<GeneralResponse> getAllTasks(
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Priority priority) {
        List<TaskResponseDTO> tasks = taskService.getAllTasks(status, priority);
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(tasks)
                .message("Las tareas han sido obtenidas exitosamente")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getTaskById(@PathVariable Long id) {
        TaskResponseDTO task = taskService.getTaskById(id);
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(task)
                .message("La tarea ha sido obtenida exitosamente")
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequestDTO request) {
        TaskResponseDTO updated = taskService.updateTask(id, request);
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(updated)
                .message("La tarea ha sido actualizada exitosamente")
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}