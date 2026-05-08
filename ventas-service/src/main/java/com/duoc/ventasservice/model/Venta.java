package com.duoc.ventasservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Venta {

    @Id
    @GeneratedValue
    private Long id;
    private String fecha;
    private Double total;
    private Long clienteId;
}