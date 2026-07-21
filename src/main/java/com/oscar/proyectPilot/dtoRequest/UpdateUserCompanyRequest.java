

package com.oscar.proyectPilot.dtoRequest;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserCompanyRequest {

    private Long userId;

    private Long companyId;

    private Long roleId;

}