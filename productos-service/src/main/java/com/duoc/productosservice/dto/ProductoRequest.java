package com.duoc.productosservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequest {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;
    @NotNull(message = "El precio es obligatorio")
    private Double precio;
    @NotNull(message = "El stock es obligatorio")
    private Integer stock;
    @Size(min = 5, max = 100,
            message = "La descripción debe tener entre 5 y 100 caracteres")
    private String descripcion;
}