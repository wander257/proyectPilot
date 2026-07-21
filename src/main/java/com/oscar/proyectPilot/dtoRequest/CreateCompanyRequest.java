
package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.CompanyStatus;
import lombok.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCompanyRequest {
    @NotBlank(message = "Company name is required")
    @Size(max = 150, message = "Company name cannot exceed 150 characters")
    private String name;

    @NotBlank(message = "NIT is required")
    @Size(max = 50, message = "NIT cannot exceed 50 characters")
    private String nit;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 150, message = "Email cannot exceed 150 characters")
    private String email;

    @Size(max = 20, message = "Phone cannot exceed 20 characters")
    private String phone;

    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;

    @Size(max = 100, message = "Country cannot exceed 100 characters")
    private String country;

    @Size(max = 50, message = "Timezone cannot exceed 50 characters")
    private String timezone;

    @NotNull(message = "Status is required")
    private CompanyStatus status;
}