package com.example.segundoparcial.service.impl;

import com.example.segundoparcial.domain.entity.Task;
import com.example.segundoparcial.domain.enums.Priority;
import com.example.segundoparcial.domain.enums.Status;
import com.example.segundoparcial.dto.request.TaskDTO.TaskRequestDTO;
import com.example.segundoparcial.dto.response.TaskResponseDTO;
import com.example.segundoparcial.exception.BusinessRuleException;
import com.example.segundoparcial.exception.ResourceNotFoundException;
import com.example.segundoparcial.mapper.TaskMapper;
import com.example.segundoparcial.repository.TaskRepository;
import com.example.segundoparcial.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO request) {
        if(taskRepository.existsByTitleIgnoreCase(request.getTitle())) {
            throw new BusinessRuleException("Ya existe una tarea con el nombre: " + request.getTitle());
        }

        Integer loggedHours = request.getLoggedHours() != null ? request.getLoggedHours() : 0;
        if(loggedHours > request.getEstimatedHours()) {
            throw new BusinessRuleException("Las horas registradas no pueden ser superadas por las horas estimadas");
        }

        if(request.getDueDate().before(new Date())) {
            throw new BusinessRuleException("La fecha de vencimiento debe ser proxima a la fecha actual");
        }

        if(request.getPriority() == null) {
            throw new BusinessRuleException("La prioridad es requerida obligatoriamente");
        }

        if(request.getLoggedHours() == null) {
            request.setLoggedHours(0);
        }

        Task task = taskMapper.toEntityCreate(request);
        Task savedTask = taskRepository.save(task);

        return taskMapper.toDto(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("La tarea no ha sido encontrada con el id: " + id));

        return taskMapper.toDto(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks(Status status, Priority priority) {
        List<Task> tasks;

        if(status != null && priority != null) {
            tasks = taskRepository.findByStatusAndPriority(status, priority);
        } else if(status != null) {
            tasks = taskRepository.findByStatus(status);
        } else if(priority != null) {
            tasks = taskRepository.findByPriority(priority);
        } else {
            tasks = taskRepository.findAll();
        }

        return tasks.stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO request) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se puede actualizar la tarea ya que no existe la tarea con el id: " + id));

        if(!existingTask.getTitle().equalsIgnoreCase(request.getTitle()) &&
                taskRepository.existsByTitleIgnoreCase(request.getTitle())) {
            throw new BusinessRuleException("Ya existe una tarea con el título que has ingresado: " + request.getTitle());
        }

        if(request.getLoggedHours() > request.getEstimatedHours()) {
            throw new BusinessRuleException("Las horas registradas no pueden superar las horas estimadas");
        }

        if(request.getDueDate().before(new Date())) {
            throw new BusinessRuleException("La fecha de vencimiento debe ser proxima a la actual que has reguistrado");
        }

        Task taskToUpdate = taskMapper.toEntityUpdate(request, id);
        if(request.getStatus() == Status.DONE || request.getStatus() == Status.CANCELLED) {
            taskToUpdate.setActive(false);
        } else {
            taskToUpdate.setActive(true);
        }

        Task updatedTask = taskRepository.save(taskToUpdate);
        return taskMapper.toDto(updatedTask);
    }

    @Override
    @Transactional
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se puede eliminar, no existe la tarea con el id: " + id));

        if(task.getStatus() == Status.IN_PROGRESS || task.getStatus() == Status.REVIEW) {
            throw new BusinessRuleException("No se puede eliminar una tarea que se encuentra en estado: " + task.getStatus());
        }

        taskRepository.deleteById(id);
    }
}