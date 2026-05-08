package com.duoc.proveedoresservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorResponse {

    private Long id;
    private String nombre;
    private String empresa;
    private String telefono;
    private String email;
}