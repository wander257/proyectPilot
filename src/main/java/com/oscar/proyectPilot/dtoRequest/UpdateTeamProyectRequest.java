package com.oscar.proyectPilot.dtoRequest;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTeamProyectRequest {

    private Long proyectId;

    private Long userCompanyId;
}
