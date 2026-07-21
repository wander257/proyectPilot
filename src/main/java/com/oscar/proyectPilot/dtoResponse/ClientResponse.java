
package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.ClientStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientResponse {

    private Long id;

    private Long companyId;

    private String companyName;

    private String name;

    private String email;

    private String phone;

    private String address;

    private ClientStatus status;
}