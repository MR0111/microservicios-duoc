package com.duoc.ventasservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaResponse {

    private Long id;
    private String fecha;
    private Double total;
    private Long clienteId;
}