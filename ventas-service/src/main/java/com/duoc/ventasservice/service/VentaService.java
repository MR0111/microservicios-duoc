package com.duoc.ventasservice.service;

import com.duoc.ventasservice.dto.VentaRequest;
import com.duoc.ventasservice.dto.VentaResponse;
import com.duoc.ventasservice.exception.VentaException;
import com.duoc.ventasservice.model.Venta;
import com.duoc.ventasservice.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService {
    private final VentaRepository repository;
    public List<Venta> listar() {
        List<Venta> ventas = repository.findAll();
        return ventas;
    }

    public VentaResponse guardar(VentaRequest request) {
        Venta venta = new Venta();
        venta.setFecha(request.getFecha());
        venta.setTotal(request.getTotal());
        venta.setClienteId(request.getClienteId());
        Venta ventaGuardada = repository.save(venta);
        VentaResponse response = new VentaResponse();
        response.setId(ventaGuardada.getId());
        response.setFecha(ventaGuardada.getFecha());
        response.setTotal(ventaGuardada.getTotal());
        response.setClienteId(ventaGuardada.getClienteId());

        return response;
    }
    public void eliminar(Long id) {

        Venta venta = repository.findById(id).orElse(null);
        if (venta == null) {
            throw new VentaException("Venta no encontradaaaa");
        }
        repository.delete(venta);
    }
}