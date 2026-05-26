package com.example.segundoparcial.dto.request.TaskDTO;

import com.example.segundoparcial.domain.enums.Priority;
import com.example.segundoparcial.domain.enums.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDTO {
    @NotBlank(message = "El titulo es requerido obligatoriamente")
    private String title;

    private String description;

    private Status status;

    @NotNull(message = "La prioridad es requerida")
    private Priority priority;

    @NotNull(message = "Las horas estimadas son requeridas")
    @Min(value = 1, message = "Las horas estimadas deben ser al menos 1")
    private Integer estimatedHours;

    @Min(value = 0, message = "Las horas registradas no pueden ser negativas")
    private Integer loggedHours;

    @NotNull(message = "La fecha es requerida obligatoriamente")
    private Date dueDate;

    @NotBlank(message = "El nombre responsable es requerido obligatoriamente")
    private String assignedTo;
}