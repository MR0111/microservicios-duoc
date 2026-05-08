package com.duoc.productosservice.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    private String mensaje;
    private int status;
    private LocalDateTime fecha;
}