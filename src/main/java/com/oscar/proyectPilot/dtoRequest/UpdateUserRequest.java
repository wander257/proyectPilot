package com.oscar.proyectPilot.dtoRequest;

import com.oscar.proyectPilot.enums.UserStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String phone;

    private String profilePhoto;

    private String language;

    private String timezone;

    private UserStatus status;

    @NotNull(message = "Role is required")
    private Long roleId;


}
