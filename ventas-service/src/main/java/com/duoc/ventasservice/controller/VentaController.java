package com.duoc.ventasservice.controller;

import com.duoc.ventasservice.dto.VentaRequest;
import com.duoc.ventasservice.dto.VentaResponse;
import com.duoc.ventasservice.model.Venta;
import com.duoc.ventasservice.service.VentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ventas")
@RequiredArgsConstructor
public class VentaController {
    private final VentaService service;

    @GetMapping
    public ResponseEntity<List<Venta>> listar(){

        return ResponseEntity.ok(service.listar());
    }
    @PostMapping
    public ResponseEntity<VentaResponse> guardar(
            @Valid @RequestBody VentaRequest request){
        VentaResponse response = service.guardar(request);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.ok("Venta eliminada correctamente");
    }
}