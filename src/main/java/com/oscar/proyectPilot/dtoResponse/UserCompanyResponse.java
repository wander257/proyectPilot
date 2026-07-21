
package com.oscar.proyectPilot.dtoResponse;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCompanyResponse {

    private Long id;

    private Long userId;

    private String userName;

    private Long companyId;

    private String companyName;

    private Long roleId;

    private String roleName;

    private LocalDateTime joinedAt;

}