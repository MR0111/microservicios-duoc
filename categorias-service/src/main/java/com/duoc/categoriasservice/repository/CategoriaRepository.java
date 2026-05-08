package com.duoc.categoriasservice.repository;

import com.duoc.categoriasservice.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}