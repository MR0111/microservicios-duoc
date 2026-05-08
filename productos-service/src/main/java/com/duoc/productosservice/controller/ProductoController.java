package com.duoc.productosservice.controller;

import com.duoc.productosservice.dto.ProductoRequest;
import com.duoc.productosservice.dto.ProductoResponse;
import com.duoc.productosservice.model.Producto;
import com.duoc.productosservice.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService service;
    @GetMapping
    public ResponseEntity<List<Producto>> listar(){

        return ResponseEntity.ok(service.listarProductos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Long id){
        return ResponseEntity.ok(service.obtenerProducto(id));
    }
    @PostMapping
    public ResponseEntity<ProductoResponse> guardar(
            @Valid @RequestBody ProductoRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.guardarProducto(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequest request){

        return ResponseEntity.ok(
                service.actualizarProducto(id, request)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}