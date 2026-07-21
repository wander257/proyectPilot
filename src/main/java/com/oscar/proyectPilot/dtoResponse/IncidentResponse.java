
package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.Priority;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncidentResponse {

    private Long id;

    private Long taskId;

    private String taskTitle;

    private String title;

    private String description;

    private Priority priority;

}