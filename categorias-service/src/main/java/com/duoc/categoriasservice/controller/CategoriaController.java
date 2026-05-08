package com.duoc.categoriasservice.controller;

import com.duoc.categoriasservice.dto.CategoriaRequest;
import com.duoc.categoriasservice.dto.CategoriaResponse;
import com.duoc.categoriasservice.model.Categoria;
import com.duoc.categoriasservice.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService service;

    @GetMapping
    public ResponseEntity<List<Categoria>> listar(){

        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> guardar(
            @RequestBody CategoriaRequest request){

        CategoriaResponse response = service.guardar(request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id){

        service.eliminar(id);

        return ResponseEntity.ok("Categoria eliminada correctamente");
    }
}