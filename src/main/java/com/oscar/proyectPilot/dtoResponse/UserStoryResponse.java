
package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.Priority;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStoryResponse {

    private Long id;

    private Long requirementId;

    private String requirementTitle;

    private String title;

    private String description;

    private Priority priority;
}