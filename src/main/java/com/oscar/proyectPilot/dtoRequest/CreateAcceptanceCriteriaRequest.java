
package com.oscar.proyectPilot.dtoRequest;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAcceptanceCriteriaRequest {

    private Long userStoryId;

    private String description;

}