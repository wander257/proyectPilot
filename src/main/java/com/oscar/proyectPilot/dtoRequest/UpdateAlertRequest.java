
package com.oscar.proyectPilot.dtoRequest;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateAlertRequest {

    private Long userId;

    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Size(max = 1000, message = "Message cannot exceed 1000 characters")
    private String message;

    private Boolean isRead;
}