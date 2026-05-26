package com.example.segundoparcial.service;

import com.example.segundoparcial.domain.enums.Priority;
import com.example.segundoparcial.domain.enums.Status;
import com.example.segundoparcial.dto.request.TaskDTO.TaskRequestDTO;
import com.example.segundoparcial.dto.response.TaskResponseDTO;

import java.util.List;

public interface TaskService {
    TaskResponseDTO createTask(TaskRequestDTO request);
    TaskResponseDTO getTaskById(Long id);
    TaskResponseDTO updateTask(Long id, TaskRequestDTO request);
    void deleteTask(Long id);
    List<TaskResponseDTO> getAllTasks(Status status, Priority priority);
}