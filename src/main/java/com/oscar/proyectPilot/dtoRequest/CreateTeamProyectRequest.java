package com.oscar.proyectPilot.dtoRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTeamProyectRequest {

    @NotNull(message = "Project is required")
    private Long proyectId;

    @NotNull(message = "UserCompany is required")
    private Long userCompanyId;
}