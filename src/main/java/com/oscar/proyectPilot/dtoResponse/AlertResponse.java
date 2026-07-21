
package com.oscar.proyectPilot.dtoResponse;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertResponse {

    private Long id;

    private Long userId;

    private String userName;

    private String title;

    private String message;

    private Boolean isRead;

}