package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.SprintStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SprintResponse {

    private Long id;

    private Long proyectId;

    private String proyectName;

    private String name;

    private String goal;

    private LocalDate startDate;

    private LocalDate endDate;

    private SprintStatus status;
}
