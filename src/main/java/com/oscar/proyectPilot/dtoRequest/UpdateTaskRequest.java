
package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.Priority;
import com.oscar.proyectPilot.enums.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTaskRequest {

    private Long userStoryId;

    private Long sprintId;

    private Long assignedToId;

    @Size(max = 150, message = "Task title cannot exceed 150 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    private Priority priority;

    private TaskStatus status;
}
