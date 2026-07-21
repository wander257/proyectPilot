
package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.ContractStatus;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateContractRequest {

    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    private Long companyId;

    private Long clientId;

    private LocalDate startDate;

    private LocalDate endDate;

    private ContractStatus status;
}
