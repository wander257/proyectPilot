

package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.ContractStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractResponse {

    private Long id;

    private Long companyId;

    private String companyName;

    private Long clientId;

    private String clientName;

    private String title;

    private String description;

    private LocalDate startDate;

    private LocalDate endDate;

    private ContractStatus status;
}