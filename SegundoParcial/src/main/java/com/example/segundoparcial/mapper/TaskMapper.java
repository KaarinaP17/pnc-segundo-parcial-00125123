package com.example.segundoparcial.mapper;

import com.example.segundoparcial.domain.entity.Task;
import com.example.segundoparcial.domain.enums.Status;
import com.example.segundoparcial.dto.request.TaskDTO.TaskRequestDTO;
import com.example.segundoparcial.dto.response.TaskResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toEntityCreate(TaskRequestDTO request) {
        if(request == null) return null;

        return Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(Status.PENDING)
                .priority(request.getPriority())
                .estimatedHours(request.getEstimatedHours())
                .loggedHours(request.getLoggedHours() != null ? request.getLoggedHours() : 0)
                .dueDate(request.getDueDate())
                .assignedTo(request.getAssignedTo())
                .active(true)
                .build();
    }

    public Task toEntityUpdate(TaskRequestDTO request, Long id) {
        if(request == null) return null;

        return Task.builder()
                .id(id)
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .priority(request.getPriority())
                .estimatedHours(request.getEstimatedHours())
                .loggedHours(request.getLoggedHours())
                .dueDate(request.getDueDate())
                .assignedTo(request.getAssignedTo())
                .build();
    }

    public TaskResponseDTO toDto(Task task) {
        if(task == null) return null;

        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .estimatedHours(task.getEstimatedHours())
                .loggedHours(task.getLoggedHours())
                .dueDate(task.getDueDate())
                .assignedTo(task.getAssignedTo())
                .active(task.getActive())
                .build();
    }
}


