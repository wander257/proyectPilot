package com.oscar.proyectPilot.dtoRequest;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateDocumentRequest {

    private Long proyectId;

    @Size(max = 150, message = "Document name cannot exceed 150 characters")
    private String name;

    @Size(max = 255, message = "File path cannot exceed 255 characters")
    private String filePath;

}