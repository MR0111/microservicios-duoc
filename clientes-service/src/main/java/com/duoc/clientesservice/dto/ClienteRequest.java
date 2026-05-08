package com.duoc.clientesservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequest {
    @NotBlank
    @NotBlank
    @Email
    private String email;
    private String telefono;
    private String apellido;
    private String nombre;
}