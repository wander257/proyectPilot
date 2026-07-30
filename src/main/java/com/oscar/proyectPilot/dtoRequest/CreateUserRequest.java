package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.UserStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserRequest {

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name cannot exceed 100 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100, message = "Last name cannot exceed 100 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 150, message = "Email cannot exceed 150 characters")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
    private String password;

    @Size(max = 20, message = "Phone cannot exceed 20 characters")
    private String phone;

    @Size(max = 255, message = "Profile photo path cannot exceed 255 characters")
    private String profilePhoto;

    @Size(max = 20, message = "Language cannot exceed 20 characters")
    private String language;

    @Size(max = 50, message = "Timezone cannot exceed 50 characters")
    private String timezone;

    @NotNull(message = "Status is required")
    private UserStatus status;

    @NotNull(message = "Role is required")
    private Long roleId;
}