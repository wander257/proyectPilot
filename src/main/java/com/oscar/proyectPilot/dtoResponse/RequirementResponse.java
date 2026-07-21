

package com.oscar.proyectPilot.dtoResponse;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequirementResponse {

    private Long id;

    private Long proyectId;

    private String proyectName;

    private String title;

    private String description;

}