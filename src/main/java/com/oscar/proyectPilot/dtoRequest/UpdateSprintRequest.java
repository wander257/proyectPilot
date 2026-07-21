
package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.SprintStatus;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateSprintRequest {
    private Long proyectId;

    @Size(max = 150, message = "Sprint name cannot exceed 150 characters")
    private String name;

    @Size(max = 1000, message = "Goal cannot exceed 1000 characters")
    private String goal;

    private LocalDate startDate;

    private LocalDate endDate;

    private SprintStatus status;


}
