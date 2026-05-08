package com.duoc.proveedoresservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorRequest {
    private String nombre;
    private String empresa;
    private String telefono;
    private String email;
}