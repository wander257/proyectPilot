package com.oscar.proyectPilot.dtoResponse;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcceptanceCriteriaResponse {

    private Long id;

    private Long userStoryId;

    private String userStoryTitle;

    private String description;

}