package com.duoc.ventasservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaRequest {
    private String fecha;
    @Positive
    private Double total;
    @NotNull
    private Long clienteId;
}