package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.ProyectStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProyectResponse {

    private Long id;

    private Long companyId;

    private String companyName;

    private Long clientId;

    private String clientName;

    private Long contractId;

    private String contractTitle;

    private String name;

    private String description;

    private LocalDate startDate;

    private LocalDate endDate;

    private ProyectStatus status;
}