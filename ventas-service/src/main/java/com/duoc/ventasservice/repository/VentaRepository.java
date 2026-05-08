package com.duoc.ventasservice.repository;

import com.duoc.ventasservice.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}