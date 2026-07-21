
package com.oscar.proyectPilot.dtoResponse;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentResponse {

    private Long id;

    private Long proyectId;

    private String proyectName;

    private String name;

    private String filePath;

}