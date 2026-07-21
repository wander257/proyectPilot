package com.oscar.proyectPilot.dtoResponse;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamProyectResponse {

    private Long id;

    private Long proyectId;

    private String proyectName;

    private Long userCompanyId;

    private String userName;

}