package com.duoc.proveedoresservice.repository;

import com.duoc.proveedoresservice.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}