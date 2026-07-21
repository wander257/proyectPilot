
package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.ProyectStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProyectRequest {

    private Long companyId;

    private Long clientId;

    private Long contractId;

    private String name;

    private String description;

    private LocalDate startDate;

    private LocalDate endDate;

    private ProyectStatus status;
}
