
package com.oscar.proyectPilot.dtoResponse;

import com.oscar.proyectPilot.enums.UserStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String profilePhoto;

    private String language;

    private String timezone;

    private UserStatus status;

    private LocalDateTime lastLogin;
}