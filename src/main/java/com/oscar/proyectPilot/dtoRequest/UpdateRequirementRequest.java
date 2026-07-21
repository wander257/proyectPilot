package com.oscar.proyectPilot.dtoRequest;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateRequirementRequest {

    private Long proyectId;

    @Size(max = 200, message = "Title cannot exceed 200 characters")
    private String title;

    @Size(max = 3000, message = "Description cannot exceed 3000 characters")
    private String description;
}