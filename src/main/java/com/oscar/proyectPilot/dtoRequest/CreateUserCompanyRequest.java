
package com.oscar.proyectPilot.dtoRequest;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserCompanyRequest {

    private Long userId;

    private Long companyId;

    private Long roleId;

}
