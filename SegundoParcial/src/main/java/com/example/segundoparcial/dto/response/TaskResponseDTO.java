package com.example.segundoparcial.dto.response;

import com.example.segundoparcial.domain.enums.Priority;
import com.example.segundoparcial.domain.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private Status status;
    private Priority priority;
    private Integer estimatedHours;
    private Integer loggedHours;
    private Date dueDate;
    private String assignedTo;
    private Boolean active;
}

