
package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.Priority;
import com.oscar.proyectPilot.enums.TaskStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {

    private Long id;

    private Long userStoryId;

    private String userStoryTitle;

    private Long sprintId;

    private String sprintName;

    private Long assignedToId;

    private String assignedToName;

    private String title;

    private String description;

    private Priority priority;

    private TaskStatus status;
}