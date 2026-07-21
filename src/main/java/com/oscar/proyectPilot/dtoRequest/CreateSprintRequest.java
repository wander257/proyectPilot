package com.oscar.proyectPilot.dtoRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.oscar.proyectPilot.enums.SprintStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateSprintRequest {


    @NotNull(message = "Project is required")
    private Long proyectId;

    @NotBlank(message = "Sprint name is required")
    @Size(max = 150, message = "Sprint name cannot exceed 150 characters")
    private String name;

    @Size(max = 1000, message = "Goal cannot exceed 1000 characters")
    private String goal;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotNull(message = "Status is required")
    private SprintStatus status;
}