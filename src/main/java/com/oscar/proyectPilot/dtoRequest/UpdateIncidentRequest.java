package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.Priority;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateIncidentRequest {

    private Long taskId;

    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    private Priority priority;

}