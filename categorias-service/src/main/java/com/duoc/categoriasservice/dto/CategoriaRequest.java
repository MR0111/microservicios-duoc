package com.duoc.categoriasservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaRequest {

    private String nombre;

    private String descripcion;
}