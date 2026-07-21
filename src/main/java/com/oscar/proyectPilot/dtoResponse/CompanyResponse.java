
package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.CompanyStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponse {

    private Long id;

    private String name;

    private String nit;

    private String email;

    private String phone;

    private String address;

    private String country;

    private String timezone;

    private CompanyStatus status;
}