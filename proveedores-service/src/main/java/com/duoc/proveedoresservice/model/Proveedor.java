package com.duoc.proveedoresservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Proveedor {
    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private String empresa;
    private String telefono;
    private String email;
}