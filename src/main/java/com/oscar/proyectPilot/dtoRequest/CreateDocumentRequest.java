package com.oscar.proyectPilot.dtoRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateDocumentRequest {

    @NotNull(message = "Project is required")
    private Long proyectId;

    @NotBlank(message = "Document name is required")
    @Size(max = 150, message = "Document name cannot exceed 150 characters")
    private String name;

    @NotBlank(message = "File path is required")
    @Size(max = 255, message = "File path cannot exceed 255 characters")
    private String filePath;

}