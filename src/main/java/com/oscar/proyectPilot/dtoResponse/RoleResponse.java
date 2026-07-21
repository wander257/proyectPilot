package com.oscar.proyectPilot.dtoResponse;




import com.oscar.proyectPilot.enums.RoleStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleResponse {

    private Long id;

    private String name;

    private String description;

    private RoleStatus status;

}