package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.Priority;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserStoryRequest {

    private Long requirementId;

    private String title;

    private String description;

    private Priority priority;

}