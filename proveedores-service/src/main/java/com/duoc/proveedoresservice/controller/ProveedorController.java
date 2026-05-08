package com.duoc.proveedoresservice.controller;

import com.duoc.proveedoresservice.dto.ProveedorRequest;
import com.duoc.proveedoresservice.dto.ProveedorResponse;
import com.duoc.proveedoresservice.model.Proveedor;
import com.duoc.proveedoresservice.service.ProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/proveedores")
@RequiredArgsConstructor
public class ProveedorController {
    private final ProveedorService service;
    @GetMapping
    public ResponseEntity<List<Proveedor>> listar(){

        return ResponseEntity.ok(service.listar());
    }
    @PostMapping
    public ResponseEntity<ProveedorResponse> guardar(
            @RequestBody ProveedorRequest request){
        ProveedorResponse response = service.guardar(request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.ok("Proveedor eliminado correctamente");
    }
}